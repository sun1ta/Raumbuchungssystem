import { Component, Input, OnChanges } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatIconModule } from '@angular/material/icon';

import { BookingService, Booking } from '../../services/booking.service';

@Component({
  selector: 'app-day-booking-list',
  standalone: true,
  imports: [
    CommonModule,
    MatIconModule
  ],
  templateUrl: './day-booking-list.component.html',
  styleUrls: ['./day-booking-list.component.css']
})
export class DayBookingListComponent implements OnChanges {

  @Input() date!: Date | null;
  bookings: Booking[] = [];

  constructor(private bookingService: BookingService) {}

  ngOnChanges(): void {
    if (!this.date) {
      this.bookings = [];
      return;
    }

    const dateString = this.formatDateLocal(this.date);

    this.bookingService.getBookings().subscribe(allBookings => {
      this.bookings = allBookings.filter(b => b.date === dateString);
    });
  }

  formatDate(dateString: string): string {
    const date = new Date(dateString);
    return date.toLocaleDateString('de-DE', {
      weekday: 'short',
      day: '2-digit',
      month: '2-digit',
      year: 'numeric'
    });
  }

  formatTime(time: string): string {
    return time.substring(0, 5);
  }

  private formatDateLocal(date: Date): string {
    const y = date.getFullYear();
    const m = String(date.getMonth() + 1).padStart(2, '0');
    const d = String(date.getDate()).padStart(2, '0');
    return `${y}-${m}-${d}`;
  }
}
``