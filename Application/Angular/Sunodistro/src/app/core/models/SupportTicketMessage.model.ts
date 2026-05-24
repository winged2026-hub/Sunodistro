export interface SupportTicketMessage {
  id?: number;
  ticketId: number;
  senderType: string;
  senderId: number;
  message: string;
  attachmentUrl?: string;
  createdAt?: string;
}