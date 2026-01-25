import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { GlobalDashboardDTO } from '../models/admin.models';

@Injectable({
  providedIn: 'root'
})
export class DashboardService {
  constructor(private http: HttpClient) {}

  getGlobalDashboard(): Observable<GlobalDashboardDTO> {
    return this.http.get<GlobalDashboardDTO>(`${environment.apiUrl}/dashboard/global`);
  }
}