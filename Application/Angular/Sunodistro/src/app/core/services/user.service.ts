import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class UserService {

  private baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) { }



  // SUBSCRITION
  subscribeUser(userId: number, planId: number) {
    const url = `${this.baseUrl}/subscriptions/subscribe`;
    return this.http.post(url, null, {
      params: {
        userId: userId,
        planId: planId
      }
    });
  }

  getSubscription(userId: number): Observable<any> {
    return this.http.get(`http://localhost:8080/api/subscription/${userId}`);
  }







  // ARTISTS
  createArtist(userId: number, artistData: any, imageFile?: File): Observable<any> {
    const formData = new FormData();
    formData.append('userId', userId.toString());
    formData.append('data', JSON.stringify(artistData));
    if (imageFile) {
      formData.append('image', imageFile);
    }
    return this.http.post(`${this.baseUrl}/artists`, formData);
  }

  getUserArtists(userId: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/artists/user/${userId}`);
  }






  // RELEASES

  createRelease(artistId: number, data: any, artwork: File, audioFiles: File[]) {
    const formData = new FormData();

    formData.append('data', JSON.stringify(data));

    if (artwork) {
      formData.append('artwork', artwork);
    }

    audioFiles.forEach(file => {
      formData.append('audioFiles', file);
    });

    return this.http.post(
      `${this.baseUrl}/releases/artist/${artistId}`,
      formData
    );
  }

  updateRelease(releaseId: number, data: any, artwork?: File) {
    const formData = new FormData();

    formData.append('data', JSON.stringify(data));

    if (artwork) {
      formData.append('artwork', artwork);
    }

    return this.http.put(
      `${this.baseUrl}/releases/update/${releaseId}`,
      formData
    );
  }

  getUserReleases(userId: number) {
    return this.http.get(`${this.baseUrl}/releases/user/${userId}`);
  }

  getArtistReleases(artistId: number) {
    return this.http.get(`${this.baseUrl}/releases/artist/${artistId}`);
  }

  deleteRelease(releaseId: number) {
    return this.http.delete(`${this.baseUrl}/releases/${releaseId}`);
  }









  // ======================
  // OAC REQUESTS
  // ======================

  // CREATE
  createOacRequest(data: any) {

    return this.http.post(
      `${this.baseUrl}/oac`,
      data
    );
  }

  // GET ALl OAC REQUESTS
  getAllOacRequests() {
    return this.http.get(
      `${this.baseUrl}/oac`
    );
  }

  // GET USER REQUESTS
  getUserOacRequests(userId: number) {

    return this.http.get(
      `${this.baseUrl}/oac/user/${userId}`
    );
  }

  // UPDATE
  updateOacRequest(
    requestId: number,
    data: any
  ) {

    return this.http.put(
      `${this.baseUrl}/oac/${requestId}`,
      data
    );
  }

  // DELETE
  deleteOacRequest(requestId: number) {

    return this.http.delete(
      `${this.baseUrl}/oac/${requestId}`
    );
  }






  // ======================
  // YOUTUBE CLAIM RELEASE
  // ======================
  createClaimRelease(data: any) {
    return this.http.post(
      `${this.baseUrl}/claim-release`,
      data
    );
  }
  // GET ALL CLAIM RELEASES
  getAllClaimReleases() {
    return this.http.get(
      `${this.baseUrl}/claim-release`
    );
  }
  getUserClaimReleases(userId: number) {
    return this.http.get(
      `${this.baseUrl}/claim-release/user/${userId}`
    );
    10
  }
  updateClaimRelease(requestId: number, data: any) {
    return this.http.put(
      `${this.baseUrl}/claim-release/${requestId}`,
      data
    );
  }
  deleteClaimRelease(requestId: number) {
    return this.http.delete(
      `${this.baseUrl}/claim-release/${requestId}`
    );
  }


}