import { Injectable } from '@angular/core';
import SockJS from 'sockjs-client/dist/sockjs';
import * as Stomp from 'stompjs';
import { Subject } from 'rxjs';
import { environment } from '../environment';
@Injectable({
  providedIn: 'root'
})
export class WebsocketService {

  private stompClient: any;
  notificationSubject = new Subject<any>();
  ticketReplySubject = new Subject<any>();
  ticketStatusSubject = new Subject<any>();
  adminNewTicketSubject = new Subject<any>();
  connect(userId: number) {
    const socket = new SockJS(environment.wsUrl);
    this.stompClient = Stomp.over(socket);
    this.stompClient.connect({}, () => {
      console.log('WebSocket Connected');
      // USER NOTIFICATIONS
      this.stompClient.subscribe(
        `/topic/notifications/${userId}`,
        (message: any) => {
          this.notificationSubject.next(
            JSON.parse(message.body)
          );
        }
      );
      // TICKET REPLIES
      this.stompClient.subscribe(
        `/topic/tickets/${userId}`,
        (message: any) => {
          this.ticketReplySubject.next(
            JSON.parse(message.body)
          );
        }
      );
      // TICKET STATUS
      this.stompClient.subscribe(
        `/topic/ticket-status/${userId}`,
        (message: any) => {
          this.ticketStatusSubject.next(
            JSON.parse(message.body)
          );
        }
      );
      // ADMIN NEW TICKETS
      3
      this.stompClient.subscribe(
        `/topic/admin/new-tickets`,
        (message: any) => {
          this.adminNewTicketSubject.next(
            JSON.parse(message.body)
          );
        }
      );
    });
  }
}