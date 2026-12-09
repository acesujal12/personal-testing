# Assignment 14: Analyze Packet Formats of Ethernet, IP, TCP, and UDP Captured Using Wireshark
**Author:** Sujal Neelesh Patil  
**Department of Computer Engineering, VIT Pune**

---

## 1. Ethernet II Frame Format (Data Link Layer - Layer 2)
Ethernet handles node-to-node physical delivery within a single local area network segment.
- **Preamble & SFD (8 bytes):** 7 bytes of alternating 1s and 0s (10101010) followed by 1 byte Start Frame Delimiter (10101011) for receiver clock synchronization.
- **Destination MAC Address (6 bytes):** Physical hardware address of the immediate receiving network interface or next-hop router.
- **Source MAC Address (6 bytes):** Physical hardware address of the transmitting network interface.
- **Type / EtherType (2 bytes):** Identifies the encapsulated Layer 3 protocol (e.g., `0x0800` for IPv4, `0x86DD` for IPv6, `0x0806` for ARP).
- **Data Payload (46 to 1500 bytes):** Encapsulated IP packet, padded if less than 46 bytes to meet minimum frame size (64 bytes total).
- **Frame Check Sequence / CRC (4 bytes):** 32-bit Cyclic Redundancy Check to detect bit errors across the physical frame.

---

## 2. IPv4 Packet Format (Network Layer - Layer 3)
IPv4 provides logical addressing, routing, and fragmentation across interconnected networks.
- **Version (4 bits):** IP version identifier (`4` for IPv4).
- **IHL (Internet Header Length - 4 bits):** Header size in 32-bit words (minimum value is 5, representing 20 bytes).
- **Type of Service / DSCP & ECN (1 byte):** Quality of service parameters and explicit congestion notification.
- **Total Length (2 bytes / 16 bits):** Complete length of the IP datagram in bytes (Header + Data).
- **Identification (2 bytes), Flags (3 bits), Fragment Offset (13 bits):** Used for packet fragmentation and reassembly across links with small MTUs.
- **Time to Live (TTL - 1 byte):** Decremented by 1 at each router hop; discards packet at 0 to avoid infinite loops.
- **Protocol (1 byte):** Identifies the encapsulated Layer 4 protocol (`6` for TCP, `17` for UDP, `1` for ICMP).
- **Header Checksum (2 bytes):** Error-checking field protecting the IP header only.
- **Source IP Address (4 bytes / 32 bits):** Logical address of the original sending host.
- **Destination IP Address (4 bytes / 32 bits):** Logical address of the ultimate recipient host.

---

## 3. TCP Segment Format (Transport Layer - Layer 4)
TCP provides connection-oriented, reliable, ordered, and error-checked byte-stream delivery.
- **Source Port (2 bytes / 16 bits):** Port number identifying the sending application process.
- **Destination Port (2 bytes / 16 bits):** Port number identifying the target application process.
- **Sequence Number (4 bytes / 32 bits):** Byte sequence tracking for reassembly and in-order delivery.
- **Acknowledgment Number (4 bytes / 32 bits):** Next byte expected from the remote sender (piggybacked ACK).
- **Data Offset / Header Length (4 bits):** Header length in 32-bit words (typically 20 bytes without options).
- **Control Flags (9 bits):** 1-bit flags controlling connection state:
  - `SYN`: Synchronize sequence numbers (connection initiation).
  - `ACK`: Acknowledgment field valid.
  - `FIN`: Finish; sender has finished sending data.
  - `RST`: Reset connection.
  - `PSH`: Push function; request receiver to flush data immediately to application.
  - `URG`: Urgent pointer field valid.
- **Window Size (2 bytes / 16 bits):** Number of bytes the receiver is currently willing to accept (flow control).
- **Checksum (2 bytes):** 16-bit one's complement sum covering pseudo-header, TCP header, and data.
- **Urgent Pointer (2 bytes):** Points to the end of urgent data if `URG` flag is set.

---

## 4. UDP Datagram Format (Transport Layer - Layer 4)
UDP provides connectionless, lightweight, low-overhead, best-effort message delivery.
- **Source Port (2 bytes / 16 bits):** Application port of the transmitting process (optional, set to 0 if not needed).
- **Destination Port (2 bytes / 16 bits):** Application port of the target process.
- **Length (2 bytes / 16 bits):** Total length of UDP datagram (minimum 8 bytes for header, plus payload).
- **Checksum (2 bytes / 16 bits):** Optional in IPv4, mandatory in IPv6; covers pseudo-header, UDP header, and payload.

---

## 5. Wireshark Capture and Inspection Instructions
1. Open Wireshark and select your active network interface (e.g., `Wi-Fi` or `Ethernet` for live internet traffic, or `Adapter for loopback traffic capture` for local socket programs).
2. Start the capture and apply display filters:
   - For TCP web traffic: `tcp.port == 443 || tcp.port == 80`
   - For UDP DNS queries: `udp.port == 53`
   - For Local Lab Sockets: `tcp.port == 5000` or `udp.port == 5000`
3. Click any captured packet in the upper packet list panel.
4. In the middle packet details panel, expand each protocol header tree:
   - Expand `Ethernet II` to view physical MACs and EtherType.
   - Expand `Internet Protocol Version 4` to view Header Length, TTL, Protocol number, and IP addresses.
   - Expand `Transmission Control Protocol` or `User Datagram Protocol` to observe Port Numbers, Flags, Sequence/ACK numbers, and Payload sizes.
5. In the bottom hex dump panel, highlight individual fields in the header tree to view the corresponding raw byte offsets.

