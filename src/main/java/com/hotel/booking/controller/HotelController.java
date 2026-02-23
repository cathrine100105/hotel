package com.hotel.booking.controller;

import com.hotel.booking.api.RoomsApi;
import com.hotel.booking.model.OrderDTO;
import com.hotel.booking.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class HotelController implements RoomsApi {

    private final HotelService hotelService;
    @Override
    public ResponseEntity<String> roomsBookingIdDelete(Integer bookingId) {
        return ResponseEntity.ok(hotelService.deleteById(bookingId));
    }

    @Override
    public ResponseEntity<OrderDTO> roomsBookingIdGet(Integer bookingId) {
        return ResponseEntity.ok(hotelService.getById(bookingId));
    }

    @Override
    public ResponseEntity<OrderDTO> roomsBookingIdPut(Integer bookingId, OrderDTO orderDTO) {
        return ResponseEntity.ok(hotelService.updateById(bookingId,orderDTO));
    }

    @Override
    public ResponseEntity<List<OrderDTO>> roomsGet() {
        return ResponseEntity.ok(hotelService.getAll());
    }

    @Override
    public ResponseEntity<OrderDTO> roomsPost(@RequestBody OrderDTO orderDTO) {
        return ResponseEntity.ok(hotelService.create(orderDTO));
    }
}
