import { useEffect, useState, type FormEvent } from "react";
import { Plus, Sparkles, Trash2 } from "lucide-react";
import { beneficiariesApi, beneficiaryTypesApi, type Beneficiary, type BeneficiaryType } from "../services/api";
import { donors as sampleDonors } from "../data";

type PageType = "beneficiaries" | "donors" | "types";
type Donor = { id: string; name: string; type: string; email: string; phone: string };
const DONORS_KEY = "ponte-do-bem.demo-donors";

export function PeoplePage({ type }: { type: PageType }) {
  return type === "beneficiaries" ? <BeneficiaryPage/> : type === "donors" ? <DonorPage/> : <BeneficiaryTypePage/>;
}

function BeneficiaryPage() {
  const [items, setItems] = useState<Beneficiary[]>([]);
  const [types, setTypes] = useState<BeneficiaryType[]>([]);
  const [error, setError] = useState("");
  const [busy, setBusy] = useState(true);
  const [showForm, setShowForm] = useState(false);
  const [editing, setEditing] = useState<Beneficiary | null>(null);
  const [saving, setSaving] = useState(false);
  const [showTypeModal, setShowTypeModal] = useState(false);
  const [typeError, setTypeError] = useState("");
  const [fieldErrors, setFieldErrors] = useState<string[]>([]);
  async function load() {
    setBusy(true); setError("");
    try { const [people, categories] = await Promise.all([beneficiariesApi.list(), beneficiaryTypesApi.list()]); setItems(people); setTypes(categories); }
    catch (e) { setError(e instanceof Error ? e.message : "Não foi possível carregar beneficiários."); }
    finally { setBusy(false); }
  }
  useEffect(() => { void load(); }, []);
  useEffect(() => { const open = () => setShowTypeModal(true); window.addEventListener("open-beneficiary-types", open); return () => window.removeEventListener("open-beneficiary-types", open); }, []);
  async function createType(event: FormEvent<HTMLFormElement>) {
    event.preventDefault(); setTypeError(""); const form = event.currentTarget; const data = new FormData(form);
    try { await beneficiaryTypesApi.create({ nome: String(data.get("nome")).trim(), descricao: String(data.get("descricao")).trim() }); const available = await beneficiaryTypesApi.list(); setTypes(available); setShowTypeModal(false); }
    catch (e) { setTypeError(e instanceof Error ? e.message : "Não foi possível cadastrar o tipo."); }
  }
  async function save(event: FormEvent<HTMLFormElement>) {
    event.preventDefault(); setError(""); setFieldErrors([]);
    const data = new FormData(event.currentTarget);
    const payload = { nome: String(data.get("nome")).trim(), telefone: String(data.get("telefone")).trim(), email: String(data.get("email")).trim(), endereco: String(data.get("endereco")).trim(), tipoBeneficiarioId: Number(data.get("tipoBeneficiarioId")) };
    const invalid = [!payload.nome && "Informe o nome.", !payload.telefone && "Informe o telefone.", !payload.email && "Informe o e-mail.", payload.email && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(payload.email) && "Informe um e-mail válido.", !payload.endereco && "Informe o endereço.", !payload.tipoBeneficiarioId && "Selecione ou cadastre um tipo de beneficiário."].filter((message): message is string => Boolean(message));
    if (invalid.length) { setFieldErrors(invalid); return; }
    setSaving(true);
    try { if (editing) await beneficiariesApi.update(editing.id, payload); else await beneficiariesApi.create(payload); setShowForm(false); setEditing(null); await load(); }
    catch (e) { setError(e instanceof Error ? e.message : "Não foi possível salvar."); }
    finally { setSaving(false); }
  }
  async function deactivate(person: Beneficiary) {
    if (!window.confirm(`Desativar o cadastro de ${person.nome}?`)) return;
    try { await beneficiariesApi.deactivate(person.id); setItems((current) => current.filter((item) => item.id !== person.id)); }
    catch (e) { setError(e instanceof Error ? e.message : "Não foi possível desativar."); }
  }
  return <section>
    <header className="mb-6 flex flex-wrap items-end justify-between gap-3"><div><h2 className="text-[23px] font-semibold">Pessoas beneficiárias</h2><p className="mt-1 text-sm text-[#858a80]">Cadastros sincronizados com a API.</p></div><button onClick={() => {setEditing(null);setShowForm(!showForm);}} className="inline-flex items-center gap-2 rounded-xl bg-[#397248] px-4 py-2.5 text-sm font-semibold text-white"><Plus size={16}/> Novo beneficiário</button></header>
    {error && <p role="alert" className="mb-4 rounded-xl bg-red-50 p-3 text-sm text-red-700">{error}</p>}
    {showForm && <form noValidate onSubmit={save} className="mb-5 grid gap-3 rounded-2xl border bg-white p-5 sm:grid-cols-2">
      {fieldErrors.length > 0 && <div role="alert" className="sm:col-span-2 rounded-xl bg-red-50 p-3 text-sm text-red-700">{fieldErrors.map((message) => <p key={message}>{message}</p>)}</div>}
      <input name="nome" required maxLength={150} placeholder="Nome completo" defaultValue={editing?.nome} className={inputClass}/><input name="telefone" required maxLength={20} placeholder="Telefone" defaultValue={editing?.telefone} className={inputClass}/><input name="email" required type="email" maxLength={150} placeholder="E-mail" defaultValue={editing?.email} className={inputClass}/><input name="endereco" required maxLength={255} placeholder="Endereço" defaultValue={editing?.endereco} className={inputClass}/>
      <div className="flex gap-2"><select name="tipoBeneficiarioId" required defaultValue={editing?.tipoBeneficiarioId ?? ""} className={`${inputClass} min-w-0 flex-1`}><option value="" disabled>Tipo de beneficiário</option>{types.map((item) => <option key={item.id} value={item.id}>{item.nome}</option>)}</select><button type="button" title="Cadastrar tipo" aria-label="Cadastrar tipo de beneficiário" onClick={() => setShowTypeModal(true)} className="grid size-11 place-items-center rounded-xl border text-[#397248]"><Plus/></button></div>
      <div className="flex gap-2"><button disabled={saving} className="rounded-xl bg-[#397248] px-4 py-2 text-sm font-semibold text-white">{saving ? "Salvando…" : "Salvar"}</button><button type="button" onClick={() => {setShowForm(false);setEditing(null);}} className="rounded-xl border px-4 py-2 text-sm">Cancelar</button></div>
    </form>}
    <div className="overflow-hidden rounded-2xl border bg-white"><div className="border-b px-5 py-4 text-sm font-semibold">{items.length} beneficiários</div>{busy ? <p className="p-8 text-sm text-[#858a80]">Carregando…</p> : items.length ? items.map((person) => <article key={person.id} className="flex flex-wrap items-center gap-3 border-b p-4 last:border-0"><Avatar name={person.nome}/><div className="min-w-0 flex-1"><strong className="text-sm">{person.nome}</strong><p className="text-xs text-[#858a80]">{person.tipoBeneficiarioNome} · {person.email} · {person.endereco}</p></div><button onClick={() => {setEditing(person);setShowForm(true);}} className="rounded-lg border px-3 py-2 text-xs">Editar</button><button onClick={() => void deactivate(person)} aria-label={`Desativar ${person.nome}`} className="rounded-lg border p-2 text-red-700"><Trash2 size={15}/></button></article>) : <p className="p-8 text-center text-sm text-[#858a80]">Nenhum beneficiário cadastrado.</p>}</div>
    {showTypeModal && <div className="fixed inset-0 z-50 grid place-items-center bg-black/40 p-4"><form onSubmit={createType} className="w-full max-w-md space-y-3 rounded-2xl bg-white p-6"><h3 className="text-lg font-semibold">Novo tipo de beneficiário</h3>{typeError && <p role="alert" className="text-sm text-red-700">{typeError}</p>}<input name="nome" required maxLength={100} placeholder="Nome do tipo" className={inputClass}/><input name="descricao" maxLength={255} placeholder="Descrição opcional" className={inputClass}/><div className="flex justify-end gap-2"><button type="button" onClick={() => setShowTypeModal(false)} className="rounded-xl border px-4 py-2">Cancelar</button><button className="rounded-xl bg-[#397248] px-4 py-2 text-white">Salvar tipo</button></div></form></div>}
    <p className="mt-4 flex gap-2 rounded-xl border border-[#eee8d8] bg-[#fbf8ef] p-4 text-xs text-[#8d7955]"><Sparkles size={15} className="shrink-0"/>A API atual não fornece renda familiar ou tamanho da família; as regras de prioridade exibidas no protótipo não são aplicadas nesta tela.</p>
  </section>;
}

function DonorPage() {
  const [items, setItems] = useState<Donor[]>(() => { try { const saved = localStorage.getItem(DONORS_KEY); if (saved) return JSON.parse(saved) as Donor[]; } catch { /* use demo data */ } return sampleDonors.map((d, i) => ({ id: `sample-${i}`, name: d.name, type: d.type, email: "", phone: "" })); });
  const [showForm, setShowForm] = useState(false);
  function submit(event: FormEvent<HTMLFormElement>) { event.preventDefault(); const fd = new FormData(event.currentTarget); const person = { id: crypto.randomUUID(), name: String(fd.get("nome")).trim(), type: String(fd.get("tipo")), email: String(fd.get("email")).trim(), phone: String(fd.get("telefone")).trim() }; const next = [person, ...items]; setItems(next); localStorage.setItem(DONORS_KEY, JSON.stringify(next)); setShowForm(false); }
  return <section><header className="mb-6 flex flex-wrap items-end justify-between gap-3"><div><h2 className="text-[23px] font-semibold">Rede de doadores</h2><p className="mt-1 text-sm text-[#858a80]">Prévia local da interface; os dados ainda não são enviados ao backend.</p></div><button onClick={() => setShowForm(!showForm)} className="inline-flex items-center gap-2 rounded-xl bg-[#397248] px-4 py-2.5 text-sm font-semibold text-white"><Plus size={16}/> Cadastrar doador</button></header>
    {showForm && <form onSubmit={submit} className="mb-5 grid gap-3 rounded-2xl border bg-white p-5 sm:grid-cols-2"><input name="nome" required maxLength={150} placeholder="Nome ou organização" className={inputClass}/><select name="tipo" className={inputClass}><option>Pessoa física</option><option>Organização</option><option>Empresa parceira</option></select><input name="email" type="email" placeholder="E-mail (opcional)" className={inputClass}/><input name="telefone" placeholder="Telefone (opcional)" className={inputClass}/><button className="w-fit rounded-xl bg-[#397248] px-4 py-2 text-sm font-semibold text-white">Salvar localmente</button></form>}
    <div className="overflow-hidden rounded-2xl border bg-white"><div className="border-b px-5 py-4 text-sm font-semibold">{items.length} doadores de demonstração</div>{items.map((d) => <article key={d.id} className="flex items-center gap-3 border-b p-4 last:border-0"><Avatar name={d.name}/><div className="flex-1"><strong className="text-sm">{d.name}</strong><p className="text-xs text-[#858a80]">{d.type}{d.email ? ` · ${d.email}` : " · Dados demonstrativos"}</p></div><button onClick={() => {if (!window.confirm(`Excluir ${d.name} dos dados locais?`)) return; const next = items.filter((item) => item.id !== d.id); setItems(next); localStorage.setItem(DONORS_KEY, JSON.stringify(next));}} aria-label={`Excluir ${d.name}`} className="rounded-lg bg-red-600 p-2 text-white hover:bg-red-700"><Trash2 size={16}/></button></article>)}</div>
  </section>;
}

function BeneficiaryTypePage() {
  const [items, setItems] = useState<BeneficiaryType[]>([]);
  const [error, setError] = useState("");
  const [notice, setNotice] = useState("");
  async function load() { try { setItems(await beneficiaryTypesApi.list()); } catch (e) { setError(e instanceof Error ? e.message : "Falha ao carregar tipos."); } }
  useEffect(() => { void load(); }, []);
  async function submit(event: FormEvent<HTMLFormElement>) { event.preventDefault(); const form = event.currentTarget; const fd = new FormData(form); setError(""); setNotice(""); try { await beneficiaryTypesApi.create({ nome: String(fd.get("nome")).trim(), descricao: String(fd.get("descricao")).trim() }); form.reset(); setNotice("Tipo cadastrado."); await load(); } catch (e) { setError(e instanceof Error ? e.message : "Falha ao cadastrar tipo."); } }
  async function deactivate(item: BeneficiaryType) { if (!window.confirm(`Desativar o tipo ${item.nome}?`)) return; try { await beneficiaryTypesApi.deactivate(item.id); setItems((current) => current.filter((row) => row.id !== item.id)); } catch (e) { setError(e instanceof Error ? e.message : "Não foi possível desativar o tipo."); } }
  return <section><h2 className="text-[23px] font-semibold">Tipos de beneficiário</h2><p className="mb-5 mt-1 text-sm text-[#858a80]">Cadastre e consulte os tipos disponíveis para os beneficiários.</p>{error && <p role="alert" className="mb-3 rounded-xl bg-red-50 p-3 text-sm text-red-700">{error}</p>}{notice && <p role="status" className="mb-3 text-sm text-green-700">{notice}</p>}<form onSubmit={submit} className="mb-5 grid gap-3 rounded-2xl border bg-white p-5 sm:grid-cols-[1fr_2fr_auto]"><input name="nome" required maxLength={100} placeholder="Nome do tipo" className={inputClass}/><input name="descricao" maxLength={255} placeholder="Descrição (opcional)" className={inputClass}/><button className="rounded-xl bg-[#397248] px-4 py-2 text-sm font-semibold text-white">Cadastrar tipo</button></form><div className="overflow-hidden rounded-2xl border bg-white">{items.map((item) => <article key={item.id} className="flex items-center gap-3 border-b p-4 last:border-0"><div className="flex-1"><strong className="text-sm">{item.nome}</strong><p className="text-xs text-[#858a80]">{item.descricao || "Sem descrição"}</p></div><button onClick={() => void deactivate(item)} aria-label={`Desativar ${item.nome}`} className="rounded-lg bg-red-600 p-2 text-white hover:bg-red-700"><Trash2 size={16}/></button></article>)}</div></section>;
}

function Avatar({ name }: { name: string }) { return <span className="grid size-10 shrink-0 place-items-center rounded-full bg-[#edf3e9] text-xs font-semibold text-[#57805b]">{name.split(" ").slice(0,2).map((p) => p[0]).join("")}</span>; }
const inputClass = "h-11 rounded-xl border border-[#e5e8e1] bg-white px-3 text-sm outline-none focus:border-[#91b394]";
