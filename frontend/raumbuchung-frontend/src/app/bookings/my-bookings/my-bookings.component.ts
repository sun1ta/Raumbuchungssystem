import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { BookingService, Booking } from '../../services/booking.service';

import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';

import { MatDialog } from '@angular/material/dialog';
import { EditBookingDialogComponent } from '../edit-booking-dialog/edit-booking-dialog.component';


@Component({
  selector: 'app-my-bookings',
  standalone: true,
  imports: [CommonModule, MatButtonModule, MatIconModule],
  templateUrl: './my-bookings.component.html',
  styleUrls: ['./my-bookings.component.css']
})
export class MyBookingsComponent implements OnInit {

  upcoming: Booking[] = [];
  past: Booking[] = [];

  editingBookingId: number | null = null;

  constructor(private bookingService: BookingService, private dialog: MatDialog) { }

  ngOnInit(): void {
    this.loadMyBookings();
  }

  loadMyBookings(): void {
    const currentUserId = 1;
    const today = new Date().toISOString().split('T')[0];

    this.bookingService.getMyBookings(currentUserId)
      .subscribe(bookings => {
        this.upcoming = bookings.filter(b => b.date >= today);
        this.past = bookings.filter(b => b.date < today);
      });
  }


  deleteBooking(id: number): void {
    if (!confirm('Möchten Sie diese Buchung wirklich löschen?')) {
      return;
    }

    this.bookingService.deleteBooking(id).subscribe(() => {
      this.loadMyBookings();
    });
  }

  editBooking(booking: Booking): void {
    const dialogRef = this.dialog.open(EditBookingDialogComponent, {
      data: {
        booking,
        allBookings: this.upcoming
      },
      maxWidth: '560px',
      width: '100%',
      panelClass: 'booking-edit-dialog',


    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.loadMyBookings();
      }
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

}
