import { ClipboardList, HandHeart, Package } from "lucide-react";
import type { Page } from "../types";

const modules: Partial<Record<Page, { title: string; summary: string; fields: string[] }>> = {
  Itens: { title: "Itens de doação", summary: "Os endpoints de ItemDoacao ainda não existem no backend. Os campos planejados são:", fields: ["ID", "Nome do item", "Categoria", "Descrição", "Quantidade", "Estado de conservação", "Data de cadastro", "Status"] },
  Solicitações: { title: "Solicitações", summary: "Os endpoints de Solicitação ainda não existem no backend. Os campos planejados são:", fields: ["ID", "Beneficiário", "Item", "Quantidade solicitada", "Justificativa", "Status"] },
  "Doações efetivadas": { title: "Doações efetivadas", summary: "Os endpoints de DoacaoEfetivada ainda não existem no backend. Os campos planejados são:", fields: ["ID", "Item", "Doador", "Beneficiário", "Data", "Observações"] },
};
const icons = { Itens: Package, Solicitações: ClipboardList, "Doações efetivadas": HandHeart };
export function FutureModulePage({ page }: { page: Page }) {
  const module = modules[page];
  if (!module) return null;
  const Icon = icons[page as keyof typeof icons];
  return <section className="max-w-3xl"><div className="mb-5 flex items-center gap-3"><span className="grid size-12 place-items-center rounded-2xl bg-[#edf4eb] text-[#397248]"><Icon size={23}/></span><div><h2 className="text-[23px] font-semibold">{module.title}</h2><p className="text-sm text-[#858a80]">Aguardando endpoints no backend</p></div></div><p className="mb-5 rounded-xl border border-[#eee8d8] bg-[#fbf8ef] p-4 text-sm leading-6 text-[#8d7955]">{module.summary} Nenhum dado de demonstração é exibido ou salvo localmente.</p><div className="rounded-2xl border bg-white p-5"><h3 className="mb-3 text-sm font-semibold">Campos previstos</h3><ul className="grid gap-2 sm:grid-cols-2">{module.fields.map((field) => <li key={field} className="rounded-xl bg-[#f7f8f5] px-3 py-2.5 text-sm text-[#596056]">{field}</li>)}</ul></div></section>;
}
