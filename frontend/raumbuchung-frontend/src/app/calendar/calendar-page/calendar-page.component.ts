import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';

import { DayBookingListComponent } from '../day-booking-list/day-booking-list.component';

import { MatIconModule } from '@angular/material/icon';

@Component({
  selector: 'app-calendar-page',
  standalone: true,
  imports: [
    CommonModule,
    MatDatepickerModule,
    MatNativeDateModule,
    MatIconModule,
    DayBookingListComponent
  ],
  templateUrl: './calendar-page.component.html',
  styleUrls: ['./calendar-page.component.css']
})
export class CalendarPageComponent {

  /** aktuell ausgewähltes Datum im Kalender */
  selectedDate: Date = new Date();

  onDateChange(date: Date | null): void {
    if (date) {
      this.selectedDate = date;
    }
  }
}