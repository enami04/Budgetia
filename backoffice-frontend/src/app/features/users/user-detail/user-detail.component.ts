import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { UserService } from '../../../core/services/user.service';
import { UserStatsDTO } from '../../../core/models/admin.models';

@Component({
  selector: 'app-user-detail',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './user-detail.component.html',
  styleUrls: ['./user-detail.component.css']
})
export class UserDetailComponent implements OnInit {
  userId: string = '';
  stats: UserStatsDTO | null = null;
  loading = true;
  error = '';

  constructor(
    private route: ActivatedRoute,
    private userService: UserService
  ) {}

  ngOnInit(): void {
    this.userId = this.route.snapshot.paramMap.get('id') || '';
    this.loadStats();
  }

  loadStats(): void {
    this.loading = true;
    this.userService.getUserStats(this.userId).subscribe({
      next: (data) => {
        this.stats = data;
        this.loading = false;
      },
      error: () => {
        this.error = 'Erreur lors du chargement des statistiques';
        this.loading = false;
      }
    });
  }

  formatCurrency(amount: number): string {
    return new Intl.NumberFormat('fr-FR', {
      style: 'currency',
      currency: 'MAD'
    }).format(amount);
  }

  formatNumber(num: number): string {
    return new Intl.NumberFormat('fr-FR').format(num);
  }

  get totalTransactions(): number {
    if (!this.stats) return 0;
    return this.stats.incomeCount + this.stats.expenseCount;
  }

  get balance(): number {
    if (!this.stats) return 0;
    return this.stats.incomeTotal - this.stats.expenseTotal;
  }
}





// import { Component, OnInit } from '@angular/core';
// import { CommonModule } from '@angular/common';
// import { ActivatedRoute, RouterModule } from '@angular/router';
// import { UserService } from '../../../core/services/user.service';
// import { UserStatsDTO } from '../../../core/models/admin.models';

// @Component({
//   selector: 'app-user-detail',
//   standalone: true,
//   imports: [CommonModule, RouterModule],
//   templateUrl: './user-detail.component.html',
//   styleUrl: './user-detail.component.css'
// })
// export class UserDetailComponent implements OnInit {
//   userId: string = '';
//   stats: UserStatsDTO | null = null;
//   loading = true;
//   error = '';

//   constructor(
//     private route: ActivatedRoute,
//     private userService: UserService
//   ) {}

//   ngOnInit(): void {
//     this.userId = this.route.snapshot.paramMap.get('id') || '';
//     this.loadStats();
//   }

//   loadStats(): void {
//     this.loading = true;
//     this.userService.getUserStats(this.userId).subscribe({
//       next: (data) => {
//         this.stats = data;
//         this.loading = false;
//       },
//       error: () => {
//         this.error = 'Erreur lors du chargement des statistiques';
//         this.loading = false;
//       }
//     });
//   }

//   formatCurrency(amount: number): string {
//     return new Intl.NumberFormat('fr-FR', {
//       style: 'currency',
//       currency: 'MAD'
//     }).format(amount);
//   }

//   formatNumber(num: number): string {
//     return new Intl.NumberFormat('fr-FR').format(num);
//   }

//   get totalTransactions(): number {
//     if (!this.stats) return 0;
//     return this.stats.incomeCount + this.stats.expenseCount;
//   }

//   get balance(): number {
//     if (!this.stats) return 0;
//     return this.stats.incomeTotal - this.stats.expenseTotal;
//   }
// }