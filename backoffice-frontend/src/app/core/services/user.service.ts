import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { UserAdminDTO, UserStatsDTO } from '../models/admin.models';

@Injectable({
  providedIn: 'root'
})
export class UserService {
  constructor(private http: HttpClient) {}

  getAllUsers(): Observable<UserAdminDTO[]> {
    return this.http.get<UserAdminDTO[]>(`${environment.apiUrl}/users/all`);
  }

  getUserStats(userId: string): Observable<UserStatsDTO> {
    return this.http.get<UserStatsDTO>(`${environment.apiUrl}/users/${userId}/stats`);
  }
}