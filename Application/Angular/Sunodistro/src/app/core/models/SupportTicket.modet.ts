export interface SupportTicket {
  id?: number;
  ticketId?: string;
  userId: number;
  category: string;
  subject: string;
  description: string;
  priority: string;
  status?: string;
  assignedTo?: number;
  createdAt?: string;
}