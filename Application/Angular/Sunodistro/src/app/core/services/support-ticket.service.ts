import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../environment';
@Injectable({
  providedIn: 'root'
})
export class SupportTicketService {

  private api = `${environment.apiUrl}/support`;
  constructor(private http: HttpClient) { }

  createTicket(data: any): Observable<any> {
    return this.http.post(
      `${this.api}/tickets`,
      data
    );
  }

  getUserTickets(userId: number): Observable<any> {
    return this.http.get(
      `${this.api}/tickets/user/${userId}`
    );
  }

  getTicketMessages(ticketId: string): Observable<any> {
    return this.http.get(
      `${this.api}/tickets/${ticketId}/messages`
    );
  }

  replyTicket(ticketId: string, data: any): Observable<any> {
    return this.http.post(
      `${this.api}/tickets/${ticketId}/reply`,
      data
    );
  }

  // ADMIN
  getAllTickets(): Observable<any> {
    return this.http.get(
      `${environment.apiUrl}/admin/support/tickets`
    );
  }

  updateTicketStatus(
    ticketId: string,
    status: string
  ): Observable<any> {
    return this.http.patch(
      `${environment.apiUrl}/admin/support/tickets/${ticketId}/status?status=$
{status}`,
      {}
    );
  }
  
  assignTicket(
    ticketId: string,
    adminId: number
  ): Observable<any> {
    return this.http.patch(
      `${environment.apiUrl}/admin/support/tickets/${ticketId}/assign?adminId=$
{adminId}`,
      {}
    );
  }
}
