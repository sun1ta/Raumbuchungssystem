package com.bertrandt.raumbuchung.service;

import com.bertrandt.raumbuchung.model.Room;
import com.bertrandt.raumbuchung.repository.RoomRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
class RoomServiceTest {

    @Autowired
    private RoomService roomService;

    @MockBean
    private RoomRepository roomRepository;

    // GET ALL

    @Test
    void shouldReturnAllRooms() {

        Room room = new Room();
        room.setId(1L);

        when(roomRepository.findAll()).thenReturn(List.of(room));

        List<Room> result = roomService.getAll();

        assertEquals(1, result.size());
        verify(roomRepository).findAll();
    }


    @Test
    void shouldReturnEmptyRoomList() {

        when(roomRepository.findAll()).thenReturn(List.of());

        List<Room> result = roomService.getAll();

        assertTrue(result.isEmpty());
    }

    // CREATE

    @Test
    void shouldCreateRoom() {

        Room room = new Room();
        room.setName("Konferenzraum");

        when(roomRepository.save(room)).thenReturn(room);

        Room result = roomService.create(room);

        assertNotNull(result);
        assertEquals("Konferenzraum", result.getName());

        verify(roomRepository).save(room);
    }


    @Test
    void shouldCallRepositorySave() {

        Room room = new Room();

        roomService.create(room);

        verify(roomRepository, times(1)).save(room);
    }
}
