import type { LucideIcon } from "lucide-react";

export type Page = "Visão geral" | "Beneficiários" | "Tipos de beneficiário" | "Doadores" | "Itens" | "Solicitações" | "Doações efetivadas";
export type NavigationItem = { label: Page; icon: LucideIcon; available: boolean };
