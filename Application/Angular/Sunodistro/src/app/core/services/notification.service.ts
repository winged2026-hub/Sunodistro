import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../environment';
@Injectable({
  providedIn: 'root'
})
export class NotificationService {
  private api = `${environment.apiUrl}/notifications`;
  constructor(private http: HttpClient) { }
  getUserNotifications(
    userId: number
  ): Observable<any> {
    return this.http.get(
      `${this.api}/${userId}`
    );
  }
  markAsRead(id: number): Observable<any> {
    return this.http.patch(
      `${this.api}/${id}/read`,
      {}
    );
  }
}