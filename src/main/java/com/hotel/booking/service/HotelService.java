package com.hotel.booking.service;

import com.hotel.booking.entity.HotelEntity;
import com.hotel.booking.model.OrderDTO;
import com.hotel.booking.repo.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;
    public OrderDTO create(OrderDTO orderDTO) {
        HotelEntity hotel = HotelEntity.builder()
                .customerName(orderDTO.getCustomerName())
                .roomType(orderDTO.getRoomType())
                .numberOfNights(orderDTO.getNumberOfNights())
                .pricePerNight(orderDTO.getPricePerNight())
                .confirmed(orderDTO.getConfirmed())
                .build();

        HotelEntity saved = hotelRepository.save(hotel);

        OrderDTO dto = new OrderDTO();

        dto.setBookingId(saved.getBookingId());
        dto.setCustomerName(saved.getCustomerName());
        dto.setNumberOfNights(saved.getNumberOfNights());
        dto.setRoomType(saved.getRoomType());
        dto.setPricePerNight(saved.getPricePerNight());
        dto.setConfirmed(saved.isConfirmed());

        return dto;
    }

    public List<OrderDTO> getAll() {
        List<HotelEntity> hotel = hotelRepository.findAll();
        List<OrderDTO> orderDTOS = new ArrayList<>();
        for(HotelEntity entity: hotel){
            OrderDTO dto = new OrderDTO();

            dto.setBookingId(entity.getBookingId());
            dto.setCustomerName(entity.getCustomerName());
            dto.setNumberOfNights(entity.getNumberOfNights());
            dto.setRoomType(entity.getRoomType());
            dto.setPricePerNight(entity.getPricePerNight());
            dto.setConfirmed(entity.isConfirmed());

            orderDTOS.add(dto);
        }
        return orderDTOS;
    }

    public OrderDTO updateById(Integer bookingId,OrderDTO orderDTO) {
        HotelEntity entity = hotelRepository.findById(bookingId).orElseThrow();

        entity.setBookingId(orderDTO.getBookingId());
        entity.setCustomerName(orderDTO.getCustomerName());
        entity.setRoomType(orderDTO.getRoomType());
        entity.setNumberOfNights(orderDTO.getNumberOfNights());
        entity.setPricePerNight(orderDTO.getPricePerNight());
        entity.setConfirmed(orderDTO.getConfirmed());

        HotelEntity saved= hotelRepository.save(entity);
        OrderDTO dto = new OrderDTO();

        dto.setBookingId(saved.getBookingId());
        dto.setCustomerName(saved.getCustomerName());
        dto.setNumberOfNights(saved.getNumberOfNights());
        dto.setRoomType(saved.getRoomType());
        dto.setPricePerNight(saved.getPricePerNight());
        dto.setConfirmed(saved.isConfirmed());

        return dto;
    }

    public OrderDTO getById(Integer bookingId) {
        HotelEntity entity = hotelRepository.findById(bookingId).orElseThrow();
        OrderDTO dto = new OrderDTO();

        dto.setBookingId(entity.getBookingId());
        dto.setCustomerName(entity.getCustomerName());
        dto.setNumberOfNights(entity.getNumberOfNights());
        dto.setRoomType(entity.getRoomType());
        dto.setPricePerNight(entity.getPricePerNight());
        dto.setConfirmed(entity.isConfirmed());

        return dto;
    }

    public String deleteById(Integer bookingId) {
        HotelEntity hotel = hotelRepository.findById(bookingId).orElseThrow();
        hotelRepository.deleteById(bookingId);
        return "Deleted Successfully";
    }
}
