import { Component, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatButtonModule } from '@angular/material/button';

import { provideNativeDateAdapter } from '@angular/material/core';

import { BookingService } from '../../services/booking.service';
import { Booking } from '../../services/booking.service';

@Component({
  selector: 'app-edit-booking-dialog',
  standalone: true,
  providers: [
    provideNativeDateAdapter()
  ],
  imports: [
    CommonModule,
    FormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatDatepickerModule,
    MatButtonModule,
    MatCardModule
  ],
  templateUrl: './edit-booking-dialog.component.html',
  styleUrls: ['./edit-booking-dialog.component.css']
})
export class EditBookingDialogComponent {

  title = '';
  participants = 1;
  startTime = '';
  endTime = '';
  date: Date | null = null;
  errorMessage = '';

  constructor(
    @Inject(MAT_DIALOG_DATA) public data: {
      booking: Booking;
      allBookings: Booking[]
    },
    private bookingService: BookingService,
    private dialogRef: MatDialogRef<EditBookingDialogComponent>
  ) {

    const booking = data.booking;

    this.title = booking.title;
    this.participants = booking.participants;
    this.startTime = booking.startTime;
    this.endTime = booking.endTime;

    this.date = booking.date ? new Date(booking.date) : null;
  }

  private formatDateLocal(date: Date): string {
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');

    return `${year}-${month}-${day}`;
  }

  save(): void {

    this.errorMessage = '';

    if (this.hasConflict()) {
      this.errorMessage =
        'Der Raum ist in diesem Zeitraum bereits belegt.';
      return;
    }

    const formattedDate = this.formatDateLocal(this.date!);

    const updatedBooking: Booking = {
      ...this.data.booking,
      title: this.title,
      date: formattedDate,
      startTime: this.startTime,
      endTime: this.endTime,
      participants: this.participants
    };

    this.bookingService
      .updateBooking(this.data.booking.id, updatedBooking)
      .subscribe(() => {
        this.dialogRef.close(true);
      });
  }

  private hasConflict(): boolean {
    if (!(this.date instanceof Date)) return false;

    const dateStr = this.formatDateLocal(this.date);
    const start = this.startTime;
    const end = this.endTime;

    return this.data.allBookings.some(b => {
      // eigene Buchung ignorieren
      if (b.id === this.data.booking.id) return false;

      //nur gleicher Tag
      if (b.date !== dateStr) return false;

      return end > b.startTime && start < b.endTime;
    });
  }

  cancel(): void {
    this.dialogRef.close(false);
  }
}
