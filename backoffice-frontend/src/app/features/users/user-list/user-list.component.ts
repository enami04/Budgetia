import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { UserService } from '../../../core/services/user.service';
import { UserAdminDTO } from '../../../core/models/admin.models';

@Component({
  selector: 'app-user-list',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './user-list.component.html',
  styleUrls: ['./user-list.component.css']
})
export class UserListComponent implements OnInit {
  users: UserAdminDTO[] = [];
  filteredUsers: UserAdminDTO[] = [];
  loading = true;
  error = '';
  
  searchTerm = '';
  startDate = '';
  endDate = '';

  constructor(private userService: UserService) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {
    this.loading = true;
    this.userService.getAllUsers().subscribe({
      next: (data) => {
        this.users = data;
        this.filteredUsers = data;
        this.loading = false;
      },
      error: () => {
        this.error = 'Erreur lors du chargement des utilisateurs';
        this.loading = false;
      }
    });
  }

  applyFilters(): void {
    this.filteredUsers = this.users.filter(user => {
      const matchesSearch = !this.searchTerm || 
        user.email.toLowerCase().includes(this.searchTerm.toLowerCase());
      
      const userDate = new Date(user.createdAt);
      const matchesStartDate = !this.startDate || 
        userDate >= new Date(this.startDate);
      const matchesEndDate = !this.endDate || 
        userDate <= new Date(this.endDate);
      
      return matchesSearch && matchesStartDate && matchesEndDate;
    });
  }

  resetFilters(): void {
    this.searchTerm = '';
    this.startDate = '';
    this.endDate = '';
    this.filteredUsers = this.users;
  }

  exportToCSV(): void {
    const headers = ['Email', 'Date de création'];
    const rows = this.filteredUsers.map(user => [
      user.email,
      new Date(user.createdAt).toLocaleDateString('fr-FR')
    ]);

    const csvContent = [
      headers.join(','),
      ...rows.map(row => row.join(','))
    ].join('\n');

    const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' });
    const link = document.createElement('a');
    const url = URL.createObjectURL(blob);
    
    link.setAttribute('href', url);
    link.setAttribute('download', `utilisateurs_${new Date().getTime()}.csv`);
    link.style.visibility = 'hidden';
    
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  }

  formatDate(dateString: string): string {
    return new Date(dateString).toLocaleDateString('fr-FR', {
      year: 'numeric',
      month: 'long',
      day: 'numeric'
    });
  }
}