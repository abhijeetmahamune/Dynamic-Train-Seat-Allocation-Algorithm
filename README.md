# Dynamic Train Seat Allocation Algorithm 🚆

This project implements a dynamic seat allocation algorithm for Indian sleeper trains to optimize seat utilization during day and night.

## Problem
Lower berths are underutilized during daytime, while night travel requires sleeping comfort.

## Solution
- Daytime: Seats are allocated for maximum capacity
- Nighttime: Berths are allocated with priority to elderly passengers
- Prevents duplicate seat allocation
- Handles real-time passenger requests

## Data Structures Used
- ArrayList for seat storage
- Queue for fast seat allocation
- HashSet for duplicate prevention
- PriorityQueue for elderly passengers

## Results
- Improves seat utilization by up to **40–50% during daytime**
- Maintains comfort and fairness during night travel

## Tech Stack
- Java
- Data Structures & Algorithms

## Future Scope
- Multi-coach support
- REST API using Spring Boot
- Real-time simulation and analytics
