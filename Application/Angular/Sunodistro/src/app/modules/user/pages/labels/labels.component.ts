import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-labels',
  imports: [CommonModule, FormsModule],
  templateUrl: './labels.component.html',
  styleUrl: './labels.component.css'
})
export class LabelsComponent {
  constructor(private router: Router) { }

  labels: any[] = [
    {
      id: 1,
      title: 'Song One',
      label: 'label A',
      date: '2026-03-01',
      status: 'Published',
      cover: 'Free Spirit (Vinyl).jpeg'
    }
  ];

  showModal = false;
  isEdit = false;
  viewMode = 'grid';
  searchText = '';
  statusFilter = '';

  form: any = {};

  newLabels() {
    this.router.navigate(['/user/new-labels']);
  }

  editLabels(r: any) {
    this.form = { ...r };
    this.isEdit = true;
    this.showModal = true;
  }

  saveLabels() {
    if (this.isEdit) {
      const index = this.labels.findIndex(r => r.id === this.form.id);
      this.labels[index] = this.form;
    } else {
      this.form.id = Date.now();
      this.labels.push(this.form);
    }
    this.closeModal();
  }

  deleteLabels(id: number) {
    if (confirm('Delete this Label?')) {
      this.labels = this.labels.filter(r => r.id !== id);
    }
  }

  closeModal() {
    this.showModal = false;
  }

  toggleView() {
    this.viewMode = this.viewMode === 'grid' ? 'table' : 'grid';
  }

  filteredLabels() {
    return this.labels.filter(r =>
      r.title.toLowerCase().includes(this.searchText.toLowerCase()) &&
      (this.statusFilter ? r.status === this.statusFilter : true)
    );
  }
}
