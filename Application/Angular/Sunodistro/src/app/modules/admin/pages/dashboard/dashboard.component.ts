import { CommonModule } from '@angular/common';
import { AfterViewInit, Component, ElementRef, ViewChild } from '@angular/core';
import Chart from 'chart.js/auto';

@Component({
  selector: 'app-dashboard',
  imports: [CommonModule],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements AfterViewInit {

  @ViewChild('lineChart') lineChart!: ElementRef;
  @ViewChild('barChart') barChart!: ElementRef;
  @ViewChild('pieChart') pieChart!: ElementRef;
  @ViewChild('doughnutChart') doughnutChart!: ElementRef;



  stats = [
    { title: 'Artists', value: 12, icon: 'bi bi-mic', growth: 12 },
    { title: 'Releases', value: 34, icon: 'bi bi-disc', growth: 8 },
    { title: 'Revenue', value: '$2,430', icon: 'bi bi-currency-dollar', growth: 18 },
    { title: 'Streams', value: '120K', icon: 'bi bi-bar-chart', growth: 25 }
  ];

  activities = [
    { text: 'New release published', time: '2 hours ago' },
    { text: 'Artist added', time: '5 hours ago' },
    { text: 'Revenue updated', time: 'Yesterday' }
  ];

  artists = [
    { name: 'Artist One', streams: '50K', growth: 12, img: 'https://i.pravatar.cc/40' },
    { name: 'Artist Two', streams: '30K', growth: 9, img: 'https://i.pravatar.cc/41' }
  ];

  ngAfterViewInit() {
    this.createLineChart();
    this.createBarChart();
    this.createPieChart();
    this.createDoughnutChart();
  }

  // 📈 Line Chart (Growth)
  createLineChart() {
    new Chart(this.lineChart.nativeElement, {
      type: 'line',
      data: {
        labels: ['Jan', 'Feb', 'Mar', 'Apr', 'May'],
        datasets: [{
          label: 'Streams',
          data: [10, 30, 20, 50, 40],
          borderColor: '#6366f1',
          backgroundColor: 'rgba(99,102,241,0.2)',
          fill: true,
          tension: 0.4
        }]
      }
    });
  }

  // 📊 Bar Chart (Compare Artists)
  createBarChart() {
    new Chart(this.barChart.nativeElement, {
      type: 'bar',
      data: {
        labels: ['Artist A', 'Artist B', 'Artist C'],
        datasets: [{
          label: 'Streams',
          data: [50, 70, 30],
          backgroundColor: ['#6366f1', '#ec4899', '#22c55e']
        }]
      }
    });
  }

  // 🥧 Pie Chart (Revenue Distribution)
  createPieChart() {
    new Chart(this.pieChart.nativeElement, {
      type: 'pie',
      data: {
        labels: ['Spotify', 'Apple Music', 'YouTube'],
        datasets: [{
          data: [40, 30, 30],
          backgroundColor: ['#1db954', '#fa57c1', '#ff0000']
        }]
      }
    });
  }

  // 🍩 Doughnut Chart (Platform Share)
  createDoughnutChart() {
    new Chart(this.doughnutChart.nativeElement, {
      type: 'doughnut',
      data: {
        labels: ['Spotify', 'Apple', 'Amazon'],
        datasets: [{
          data: [60, 25, 15],
          backgroundColor: ['#1db954', '#a855f7', '#f59e0b']
        }]
      }
    });
  }

}
