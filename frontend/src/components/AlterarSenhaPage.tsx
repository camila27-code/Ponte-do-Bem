import { useState, type FormEvent } from "react";
import { authApi, clearToken, saveToken } from "../services/api";

export function AlterarSenhaPage({ onAuthenticated }: { onAuthenticated: () => void }) {
  const [error, setError] = useState("");
  const [busy, setBusy] = useState(false);

  async function submit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    setError("");
    const data = new FormData(event.currentTarget);
    const novaSenha = String(data.get("novaSenha") ?? "");
    const confirmacao = String(data.get("confirmacao") ?? "");
    if (novaSenha.length < 8) return setError("A senha deve ter no mínimo 8 caracteres.");
    if (novaSenha !== confirmacao) return setError("As senhas informadas não coincidem.");

    setBusy(true);
    try {
      const response = await authApi.alterarSenha(novaSenha);
      saveToken(response.accessToken);
      onAuthenticated();
    } catch (cause) {
      setError(cause instanceof Error ? cause.message : "Não foi possível alterar a senha.");
    } finally {
      setBusy(false);
    }
  }

  return <main className="grid min-h-screen place-items-center bg-[#f7f8f5] p-4">
    <section className="w-full max-w-md rounded-3xl border border-[#e9ebe5] bg-white p-7 shadow-sm md:p-9">
      <h1 className="text-2xl font-semibold">Crie uma nova senha</h1>
      <p className="mb-6 mt-2 text-sm text-[#858a80]">Sua senha provisória precisa ser alterada antes de continuar.</p>
      <form onSubmit={submit} className="space-y-4">
        <label className="block text-sm">Nova senha<input name="novaSenha" type="password" required minLength={8} autoComplete="new-password" className={fieldClass}/></label>
        <label className="block text-sm">Confirme a nova senha<input name="confirmacao" type="password" required minLength={8} autoComplete="new-password" className={fieldClass}/></label>
        {error && <p role="alert" className="rounded-xl bg-red-50 p-3 text-sm text-red-700">{error}</p>}
        <button disabled={busy} className="w-full rounded-xl bg-[#397248] px-4 py-3 text-sm font-semibold text-white disabled:opacity-60">{busy ? "Salvando…" : "Alterar senha"}</button>
      </form>
      <button onClick={() => { clearToken(); window.location.reload(); }} className="mt-5 text-sm font-medium text-[#397248]">Sair</button>
    </section>
  </main>;
}

const fieldClass = "mt-1.5 h-11 w-full rounded-xl border border-[#e5e8e1] px-3 outline-none focus:border-[#91b394]";
