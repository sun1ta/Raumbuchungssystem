import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';


export interface RoomCard {
  id: number;
  name: string;
  floor: string;
  building: string;
  capacity: number;
  equipment: string[];
  imageUrl?: string;
}

@Component({
  selector: 'app-room-card',
  standalone: true,
  imports: [CommonModule, RouterModule, MatCardModule, MatButtonModule, MatIconModule],
  templateUrl: './room-card.component.html',
  styleUrls: ['./room-card.component.css']
})
export class RoomCardComponent {

  @Input() room!: RoomCard;

  onImageError(event: Event): void {
    const img = event.target as HTMLImageElement;
    img.src = '/assets/rooms/placeholder.png';
  }


}
