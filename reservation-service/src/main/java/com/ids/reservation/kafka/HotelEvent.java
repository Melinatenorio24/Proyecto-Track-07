package com.ids.reservation.kafka;

public class HotelEvent {
    private Long reservationId;
    private Long roomId;
    private String status;

    public HotelEvent() {}

    public HotelEvent(Long reservationId, Long roomId, String status) {
        this.reservationId = reservationId;
        this.roomId = roomId;
        this.status = status;
    }

    public Long getReservationId() { return reservationId; }
    public void setReservationId(Long reservationId) { this.reservationId = reservationId; }
    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
