import { ArrowRight, ClipboardList, HandHeart, HeartHandshake, Package, Tags, Users } from "lucide-react";
import type { Page } from "../types";

export function HomePage({ onNavigate, perfil }: { onNavigate: (page: Page) => void; perfil: string }) {
  const sections: { page: Page; title: string; description: string; icon: typeof Users; ready: boolean; requiredProfile?: string }[] = [
    { page: "Beneficiários", title: "Beneficiários", description: "Gerencie os cadastros de beneficiários disponíveis na API.", icon: Users, ready: true },
    { page: "Tipos de beneficiário", title: "Tipos de beneficiário", description: "Cadastre tipos (ADMIN ou BENEFICIARIO); edição e desativação exigem ADMIN.", icon: Tags, ready: true, requiredProfile: "ADMIN ou BENEFICIARIO" },
    { page: "Doadores", title: "Doadores", description: "Cadastre doadores e mantenha seus dados sincronizados com a API.", icon: HeartHandshake, ready: true, requiredProfile: "ADMIN ou DOADOR" },
    { page: "Itens", title: "Itens de doação", description: "Módulo preparado para nome, categoria, descrição, quantidade, conservação, data e status.", icon: Package, ready: false },
    { page: "Solicitações", title: "Solicitações", description: "Módulo preparado para beneficiário, item, quantidade, justificativa e status.", icon: ClipboardList, ready: false },
    { page: "Doações efetivadas", title: "Doações efetivadas", description: "Módulo preparado para registrar item, doador, beneficiário, data e observações.", icon: HandHeart, ready: false },
  ];
  const visibleSections = sections.filter(({ page }) => page !== "Beneficiários" || perfil === "ADMIN" || perfil === "BENEFICIARIO");
  return <div className="space-y-8">
    <section className="rounded-[28px] bg-[#e9f2e7] px-6 py-10 md:px-12 md:py-14">
      <p className="text-sm font-semibold text-[#397248]">Ponte do Bem · painel de gestão</p>
      <h2 className="mt-4 max-w-2xl text-3xl font-bold leading-tight tracking-[-0.05em] text-[#263b2a] md:text-5xl">Cadastros e operações da rede solidária.</h2>
      <p className="mt-4 max-w-2xl text-sm leading-7 text-[#627463]">Os módulos disponíveis consultam e atualizam os dados do backend. Os módulos de itens, solicitações e doações efetivadas ficam preparados até a API correspondente estar disponível.</p>
    </section>
    <section aria-labelledby="modules-title">
      <h2 id="modules-title" className="mb-4 text-xl font-bold">Módulos</h2>
      <div className="grid gap-4 md:grid-cols-2 xl:grid-cols-3">{visibleSections.map(({ page, title, description, icon: Icon, ready, requiredProfile }) => <article key={page} className="rounded-2xl border border-[#e9ebe5] bg-white p-5">
        <span className="grid size-10 place-items-center rounded-xl bg-[#edf4eb] text-[#397248]"><Icon size={20}/></span>
        <h3 className="mt-4 text-sm font-bold">{title}</h3><p className="mt-2 min-h-12 text-sm leading-6 text-[#858a80]">{description}</p>
        {ready && (!requiredProfile || requiredProfile === "ADMIN" && perfil === "ADMIN" || requiredProfile === "ADMIN ou DOADOR" && ["ADMIN", "DOADOR"].includes(perfil) || requiredProfile === "ADMIN ou BENEFICIARIO" && ["ADMIN", "BENEFICIARIO"].includes(perfil))
          ? <button onClick={() => onNavigate(page)} className="mt-4 inline-flex items-center gap-2 text-sm font-semibold text-[#397248]">{page === "Doadores" ? "Cadastrar doador" : page === "Tipos de beneficiário" ? "Cadastrar tipo" : "Abrir módulo"} <ArrowRight size={15}/></button>
          : ready ? <span className="mt-4 inline-block text-xs text-[#858a80]">Acesso de cadastro: {requiredProfile}</span>
          : <span className="mt-4 inline-block rounded-full bg-[#f4f1e9] px-3 py-1 text-xs font-medium text-[#8d7955]">Aguardando API</span>}
      </article>)}</div>
    </section>
  </div>;
}
