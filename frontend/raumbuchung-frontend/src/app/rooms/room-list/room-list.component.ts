import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { RoomService } from '../../services/room.service';
import { RoomCardComponent, RoomCard } from '../room-card/room-card.component';

@Component({
  selector: 'app-room-list',
  standalone: true,
  imports: [CommonModule, RoomCardComponent, FormsModule],
  templateUrl: './room-list.component.html',
  styleUrls: ['./room-list.component.css']
})
export class RoomListComponent implements OnInit {

  searchTerm: string = '';
  selectedBuilding: string = 'ALL';
  selectedCapacity: string = 'ALL';
  selectedEquipment: string = 'ALL';

  availableBuildings: string[] = [];
  availableCapacities: number[] = [];
  availableEquipment: string[] = [];

  allRoomCards: RoomCard[] = [];
  roomCards: RoomCard[] = [];


  constructor(private roomService: RoomService) { }

  ngOnInit(): void {
    this.roomService.getRooms().subscribe(rooms => {

      this.allRoomCards = rooms.map(room => ({
        id: room.id,
        name: room.name,
        floor: room.floor,
        building: room.building.name,
        capacity: room.capacity,
        equipment: room.equipment.map(e => e.name),
        imageUrl: `/assets/rooms/room-${room.id}.png`
      }));

      // Zu Beginn: alle Räume anzeigen
      this.roomCards = [...this.allRoomCards];

      // Filteroptionen aufbauen
      this.buildFilterOptions();
    });
  }

  applyFilters(): void {
    this.roomCards = this.allRoomCards.filter(room => {

      const matchesSearch =
        room.name.toLowerCase().includes(this.searchTerm.toLowerCase());

      const matchesBuilding =
        this.selectedBuilding === 'ALL' ||
        room.building === this.selectedBuilding;

      const matchesCapacity =
        this.selectedCapacity === 'ALL' ||
        room.capacity >= Number(this.selectedCapacity);

      const matchesEquipment =
        this.selectedEquipment === 'ALL' ||
        room.equipment.includes(this.selectedEquipment);

      return (
        matchesSearch &&
        matchesBuilding &&
        matchesCapacity &&
        matchesEquipment
      );
    });
  }

  buildFilterOptions(): void {

    // Standorte (Gebäude)
    this.availableBuildings = Array.from(
      new Set(this.allRoomCards.map(room => room.building))
    );

    // Kapazitäten 
    this.availableCapacities = Array.from(
      new Set(this.allRoomCards.map(room => room.capacity))
    ).sort((a, b) => a - b);

    // Ausstattung 
    this.availableEquipment = Array.from(
      new Set(this.allRoomCards.flatMap(room => room.equipment))
    );
  }
}