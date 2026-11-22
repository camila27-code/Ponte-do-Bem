const API_BASE_URL = "/api";
const TOKEN_KEY = "ponte-do-bem.token";

export interface ApiError extends Error { status: number }

export function getToken() { return localStorage.getItem(TOKEN_KEY); }
export function saveToken(token: string) { localStorage.setItem(TOKEN_KEY, token); }
export function clearToken() { localStorage.removeItem(TOKEN_KEY); }

export async function request<T>(path: string, init: RequestInit = {}): Promise<T> {
  const headers = new Headers(init.headers);
  if (init.body && !headers.has("Content-Type")) headers.set("Content-Type", "application/json");
  const token = getToken();
  if (token) headers.set("Authorization", `Bearer ${token}`);
  const response = await fetch(`${API_BASE_URL}${path}`, { ...init, headers });
  if (response.status === 204) return undefined as T;
  const payload = await response.json().catch(() => null);
  if (!response.ok) {
    if (response.status === 401) {
      clearToken();
      window.dispatchEvent(new Event("ponte-do-bem:session-expired"));
    }
    const validation = payload?.erros && typeof payload.erros === "object" ? Object.values(payload.erros).join(" ") : "";
    const statusMessage: Record<number, string> = {
      401: "Sua sessão expirou ou não é válida. Entre novamente.",
      403: "Seu perfil não tem permissão para esta ação.",
      404: "O recurso solicitado não foi encontrado.",
      409: "Já existe um cadastro com esses dados.",
      502: "O servidor está temporariamente indisponível. Tente novamente em instantes.",
      503: "O serviço está temporariamente indisponível. Tente novamente em instantes.",
    };
    const error = new Error(validation || payload?.mensagem || payload?.message || statusMessage[response.status] || `Falha na API (HTTP ${response.status}).`) as ApiError;
    error.status = response.status;
    throw error;
  }
  return payload as T;
}

export interface LoginResponse { accessToken: string; tokenType: string; expiresIn: number }
export interface User { id: number; nome: string; email: string; perfil: "ADMIN" | "DOADOR" | "BENEFICIARIO"; ativo: boolean }
export interface Beneficiary { id: number; nome: string; telefone: string; email: string; endereco: string; tipoBeneficiarioId: number; tipoBeneficiarioNome: string; ativo: boolean }
export interface Donor { id: number; nome: string; telefone: string; email: string; endereco: string; ativo: boolean }
export interface BeneficiaryType { id: number; nome: string; descricao: string; ativo: boolean }
export type BeneficiaryPayload = Pick<Beneficiary, "nome" | "telefone" | "email" | "endereco" | "tipoBeneficiarioId">;
export type DonorPayload = Pick<Donor, "nome" | "telefone" | "email" | "endereco">;

export interface ItemDoacao {
  id: number;
  nome: string;
  categoriaItem: "ALIMENTOS" | "ROUPAS_E_CALCADOS" | "HIGIENE_PESSOAL" | "MATERIAIS_DE_LIMPEZA" | "MOVEIS_E_ELETRODOMESTICOS" | "BRINQUEDOS" | "LIVROS_MATERIAIS_ESCOLARES" | "RACAO_ITENS_PARA_ANIMAIS";
  descricao: string;
  quantidade: number;
  estadoConservacao: "NOVO" | "SEMINOVO" | "USADO_BOM_ESTADO" | "USADO_ESTADO_REGULAR";
  dataCadastro: string;
  statusItemDoacao: "DISPONIVEL" | "RESERVADO" | "INATIVO";
  ativo: boolean;
  doadorId: number;
  doadorNome: string;
}
export type ItemDoacaoPayload = Pick<ItemDoacao, "nome" | "descricao" | "quantidade" | "categoriaItem" | "estadoConservacao" | "doadorId">;
export interface Solicitacao {
  id: number;
  beneficiarioId: number;
  itemId: number;
  quantidadeSolicitada: number;
  justificativa: string;
  status: string;
}
export interface DoacaoEfetivada {
  id: number;
  itemId: number;
  doadorId: number;
  beneficiarioId: number;
  data: string;
  observacoes: string;
}

export const authApi = {
  login: (email: string, senha: string) => request<LoginResponse>("/auth/login", { method: "POST", body: JSON.stringify({ email, senha }) }),
  register: (nome: string, email: string, senha: string) => request<User>("/usuarios", { method: "POST", body: JSON.stringify({ nome, email, senha }) }),
};
export const beneficiariesApi = {
  list: () => request<Beneficiary[]>("/beneficiarios"),
  create: (body: BeneficiaryPayload) => request<Beneficiary>("/beneficiarios", { method: "POST", body: JSON.stringify(body) }),
  update: (id: number, body: BeneficiaryPayload) => request<Beneficiary>(`/beneficiarios/${id}`, { method: "PUT", body: JSON.stringify(body) }),
  deactivate: (id: number) => request<void>(`/beneficiarios/${id}`, { method: "DELETE" }),
};
export const donorsApi = {
  list: () => request<Donor[]>("/doador"),
  create: (body: DonorPayload) => request<Donor>("/doador", { method: "POST", body: JSON.stringify(body) }),
  update: (id: number, body: DonorPayload) => request<Donor>(`/doador/${id}`, { method: "PUT", body: JSON.stringify(body) }),
  deactivate: (id: number) => request<void>(`/doador/${id}`, { method: "DELETE" }),
};
export const beneficiaryTypesApi = {
  list: () => request<BeneficiaryType[]>("/tipos-beneficiarios"),
  create: (body: { nome: string; descricao: string }) => request<BeneficiaryType>("/tipos-beneficiarios", { method: "POST", body: JSON.stringify(body) }),
  update: (id: number, body: { nome: string; descricao: string }) => request<BeneficiaryType>(`/tipos-beneficiarios/${id}`, { method: "PUT", body: JSON.stringify(body) }),
  deactivate: (id: number) => request<void>(`/tipos-beneficiarios/${id}`, { method: "DELETE" }),
};
export const itemDonationsApi = {
  list: () => request<ItemDoacao[]>("/itens-doacao"),
  get: (id: number) => request<ItemDoacao>(`/itens-doacao/${id}`),
  create: (body: ItemDoacaoPayload) => request<ItemDoacao>("/itens-doacao", { method: "POST", body: JSON.stringify(body) }),
  update: (id: number, body: ItemDoacaoPayload) => request<ItemDoacao>(`/itens-doacao/${id}`, { method: "PUT", body: JSON.stringify(body) }),
  deactivate: (id: number) => request<void>(`/itens-doacao/${id}`, { method: "DELETE" }),
};

export function userFromToken(token: string): Pick<User, "email" | "perfil"> | null {
  try {
    const payload = token.split(".")[1].replace(/-/g, "+").replace(/_/g, "/");
    const claims = JSON.parse(atob(payload)) as { sub?: string; exp?: number; authorities?: string[] };
    if (claims.exp && claims.exp * 1000 <= Date.now()) return null;
    const role = claims.authorities?.find((value) => value.startsWith("ROLE_"))?.slice(5) as User["perfil"] | undefined;
    return claims.sub && role ? { email: claims.sub, perfil: role } : null;
  } catch { return null; }
}
