import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { NgxMaterialTimepickerModule } from 'ngx-material-timepicker';

import { RoomService, Room } from '../../services/room.service';
import { BookingService, Booking, BookingRequest } from '../../services/booking.service';

import { MatIconModule } from '@angular/material/icon';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule, provideNativeDateAdapter } from '@angular/material/core';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';

@Component({
  selector: 'app-room-detail',
  standalone: true,
  providers: [
    provideNativeDateAdapter()
  ],
  imports: [
    CommonModule,
    FormsModule,
    MatIconModule,
    MatCardModule,
    MatButtonModule,
    MatFormFieldModule,
    MatInputModule,
    MatDatepickerModule,
    MatNativeDateModule,
    MatSnackBarModule,
  ],
  templateUrl: './room-detail.component.html',
  styleUrls: ['./room-detail.component.css']
})
export class RoomDetailComponent implements OnInit {

  room!: Room;

  title = '';
  date: Date | null = null;
  startTime = '08:00';
  endTime = '09:00';
  participants = 1;
  errorMessage = '';

  upcomingBookings: Booking[] = [];
  pastBookings: Booking[] = [];

  constructor(
    private route: ActivatedRoute,
    private roomService: RoomService,
    private bookingService: BookingService,
    private snackBar: MatSnackBar
  ) { }

  ngOnInit(): void {
    const roomId = Number(this.route.snapshot.paramMap.get('id'));

    this.roomService.getRooms().subscribe(rooms => {
      this.room = rooms.find(r => r.id === roomId)!;
    });

    this.loadBookings(roomId);
  }

  loadBookings(roomId: number): void {
    const today = this.formatDateLocal(new Date());

    this.bookingService.getBookings().subscribe(bookings => {

      const roomBookings = bookings.filter(
        b => b.room.id === roomId
      );

      this.upcomingBookings = roomBookings.filter(
        b => b.date >= today
      );

      this.pastBookings = roomBookings.filter(
        b => b.date < today
      );
    });
  }

  private formatDateLocal(date: Date): string {
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');

    return `${year}-${month}-${day}`;
  }

  submitBooking(form: any): void {

    this.errorMessage = '';

    if (!(this.date instanceof Date)) {
      this.errorMessage = 'Bitte ein gültiges Datum auswählen.';
      return;
    }
    if (this.startTime >= this.endTime) {
      this.errorMessage = 'Endzeit muss nach der Startzeit liegen.';
      return;
    }

    const formattedDate = this.formatDateLocal(this.date);

    const booking: BookingRequest = {
      title: this.title,
      room: { id: this.room.id },
      user: { id: 1 },
      date: formattedDate,
      startTime: this.startTime,
      endTime: this.endTime,
      participants: this.participants
    };

    this.bookingService.createBooking(booking).subscribe({
      next: () => {
        this.loadBookings(this.room.id);

        form.resetForm();
        this.resetForm();

        this.snackBar.open(
          'Buchung erfolgreich erstellt',
          'OK',
          {
            duration: 3000,
            horizontalPosition: 'center',
            verticalPosition: 'bottom'
          }
        );
      },
      error: () => {
        this.errorMessage = 'Raum ist im gewünschten Zeitraum bereits belegt.';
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

  isInvalidTime(): boolean {
    return this.startTime >= this.endTime;
  }

  resetForm(): void {
    this.title = '';
    this.date = null;
    this.startTime = '';
    this.endTime = '';
    this.participants = 1;
  }
}
