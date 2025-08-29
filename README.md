***ความสัมพันธ์ของ Entity
1. Customer – Booking (One-to-Many)
- ลูกค้าหนึ่งคนสามารถมีหลายการจอง (List<Booking> ใน Customer)
- Booking เป็นของลูกค้าหนึ่งคนเท่านั้น (customer ใน Booking)
2. Booking – Room (Many-to-One)
- การจองหลายครั้งสามารถเป็นของห้องเดียวกันได้
- การจองแต่ละครั้งอ้างอิงถึงห้องเพียงหนึ่งห้อง (room ใน Booking)
3. Room – RoomDetail (One-to-One)
- ห้องหนึ่งมีรายละเอียดห้องเพียงหนึ่ง (RoomDetail)
- RoomDetail อ้างอิงกับ Room เพียงหนึ่งห้อง

