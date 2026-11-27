import { useState, type FormEvent } from "react";
import { HeartHandshake } from "lucide-react";
import { authApi, saveToken } from "../services/api";

export function AuthPage({ onAuthenticated }: { onAuthenticated: () => void }) {
  const [mode, setMode] = useState<"login" | "register">("login");
  const [perfilCadastro, setPerfilCadastro] = useState<"BENEFICIARIO" | "DOADOR">("BENEFICIARIO");
  const [error, setError] = useState("");
  const [message, setMessage] = useState("");
  const [busy, setBusy] = useState(false);

  async function submit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault(); setError(""); setMessage("");
    const data = new FormData(event.currentTarget);
    try {
      const nome = String(data.get("nome") ?? "").trim();
      const email = String(data.get("email") ?? "").trim();
      const senha = String(data.get("senha") ?? "");
      if (mode === "register") {
        if (!nome) { setError("Informe seu nome."); return; }
        if (nome.length > 150) { setError("O nome deve ter no máximo 150 caracteres."); return; }
        if (!email || !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) { setError("Informe um e-mail válido."); return; }
        if (email.length > 150) { setError("O e-mail deve ter no máximo 150 caracteres."); return; }
        if (!senha.trim()) { setError("Informe sua senha."); return; }
        if (senha.length < 8) { setError("A senha deve ter no mínimo 8 caracteres."); return; }
      } else {
        if (!email || !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) { setError("Informe um e-mail válido."); return; }
        if (!senha.trim()) { setError("Informe sua senha."); return; }
      }
      setBusy(true);
      if (mode === "register") {
        await authApi.register(nome, email, senha, perfilCadastro);
        setMessage("Conta criada. Entre com seu e-mail e senha."); setMode("login");
      } else {
        const result = await authApi.login(email, senha);
        saveToken(result.accessToken); onAuthenticated();
      }
    } catch (cause) { setError(cause instanceof Error ? cause.message : "Falha de conexão com a API."); }
    finally { setBusy(false); }
  }

  return <main className="grid min-h-screen place-items-center bg-[#f7f8f5] p-4">
    <section className="w-full max-w-md rounded-3xl border border-[#e9ebe5] bg-white p-7 shadow-sm md:p-9">
      <div className="mb-7 flex items-center gap-3 text-[#397248]"><HeartHandshake size={30}/><div><strong className="block text-xl">ponte do bem</strong><span className="text-xs text-[#858a80]">REDE SOLIDÁRIA</span></div></div>
      <h1 className="text-2xl font-semibold">{mode === "login" ? "Acesse sua conta" : "Crie sua conta"}</h1>
      <p className="mb-6 mt-2 text-sm text-[#858a80]">{mode === "login" ? "Entre para continuar na rede solidária." : "Informe nome, e-mail e senha para criar sua conta."}</p>
      <form className="space-y-4" onSubmit={submit}>
        {mode === "register" && <fieldset className="grid grid-cols-2 gap-2"><legend className="mb-2 text-sm">Tipo de conta</legend><button type="button" aria-pressed={perfilCadastro === "BENEFICIARIO"} onClick={() => setPerfilCadastro("BENEFICIARIO")} className={`rounded-xl border px-3 py-2 text-sm ${perfilCadastro === "BENEFICIARIO" ? "border-[#397248] bg-[#edf4eb] text-[#397248]" : ""}`}>Beneficiário</button><button type="button" aria-pressed={perfilCadastro === "DOADOR"} onClick={() => setPerfilCadastro("DOADOR")} className={`rounded-xl border px-3 py-2 text-sm ${perfilCadastro === "DOADOR" ? "border-[#397248] bg-[#edf4eb] text-[#397248]" : ""}`}>Doador</button></fieldset>}
        {mode === "register" && <label className="block text-sm">Nome<input name="nome" required maxLength={150} className={fieldClass} autoComplete="name"/></label>}
        <label className="block text-sm">E-mail<input name="email" type="email" required maxLength={150} className={fieldClass} autoComplete="email"/></label>
        <label className="block text-sm">Senha<input name="senha" type="password" required minLength={mode === "register" ? 8 : 1} className={fieldClass} autoComplete={mode === "login" ? "current-password" : "new-password"}/></label>
        {error && <p role="alert" className="rounded-xl bg-red-50 p-3 text-sm text-red-700">{error}</p>}
        {message && <p role="status" className="rounded-xl bg-green-50 p-3 text-sm text-green-800">{message}</p>}
        <button disabled={busy} className="w-full rounded-xl bg-[#397248] px-4 py-3 text-sm font-semibold text-white disabled:opacity-60">{busy ? "Aguarde…" : mode === "login" ? "Entrar" : "Criar conta"}</button>
      </form>
      <button className="mt-5 text-sm font-medium text-[#397248]" onClick={() => {setMode(mode === "login" ? "register" : "login");setError("");setMessage("");}}>{mode === "login" ? "Ainda não tem conta? Cadastre-se" : "Já tem conta? Entrar"}</button>
    </section>
  </main>;
}

const fieldClass = "mt-1.5 h-11 w-full rounded-xl border border-[#e5e8e1] px-3 outline-none focus:border-[#91b394]";
