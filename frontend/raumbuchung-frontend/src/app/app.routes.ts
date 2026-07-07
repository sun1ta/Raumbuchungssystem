import { Routes } from '@angular/router';
import { RoomListComponent } from './rooms/room-list/room-list.component';
import { BookingListComponent } from './bookings/booking-list/booking-list.component';
import { BookingFormComponent } from './bookings/booking-form/booking-form.component';
import { RoomDetailComponent } from './rooms/room-detail/room-detail.component';
import { MyBookingsComponent } from './bookings/my-bookings/my-bookings.component';
import { CalendarPageComponent } from './calendar/calendar-page/calendar-page.component';

export const routes: Routes = [
  { path: 'rooms', component: RoomListComponent },
  { path: 'rooms/:id', component: RoomDetailComponent },
  { path: 'my-bookings', component: MyBookingsComponent },
  { path: 'calendar', component: CalendarPageComponent },
  { path: 'bookings/new', component: BookingFormComponent },
  { path: '', redirectTo: '/rooms', pathMatch: 'full' }
];