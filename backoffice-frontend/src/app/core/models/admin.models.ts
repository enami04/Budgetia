export interface LoginRequest {
  email: string;
  password: string;
}

export interface LoginResponse {
  token: string;
}

export interface GlobalDashboardDTO {
  totalUsers: number;
  totalIncome: number;
  totalExpense: number;
  totalTransactions: number;
}

export interface UserAdminDTO {
  id: string;
  email: string;
  createdAt: string;
}

export interface UserStatsDTO {
  incomeCount: number;
  expenseCount: number;
  incomeTotal: number;
  expenseTotal: number;
}