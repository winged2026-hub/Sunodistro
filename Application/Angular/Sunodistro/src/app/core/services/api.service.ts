import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ApiService {

  private baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) { }



  // RELEASES
  getAllReleases(): Observable<any> {
    return this.http.get(`${this.baseUrl}/releases`);
  }



  // ARTISTS
  getAllArtists(): Observable<any> {
    return this.http.get(`${this.baseUrl}/artists`);
  }
}
