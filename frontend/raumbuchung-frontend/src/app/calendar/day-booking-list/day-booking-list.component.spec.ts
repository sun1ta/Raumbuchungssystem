import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DayBookingListComponent } from './day-booking-list.component';

describe('DayBookingListComponent', () => {
  let component: DayBookingListComponent;
  let fixture: ComponentFixture<DayBookingListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DayBookingListComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(DayBookingListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
