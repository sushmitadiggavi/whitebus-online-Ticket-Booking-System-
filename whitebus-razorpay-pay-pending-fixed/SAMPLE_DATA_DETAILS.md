# WhiteBus Sample Data

This project inserts sample data automatically on startup when `Bagalkot` is not already present in the `station` table.

## Application Settings

- App URL: `http://localhost:8081`
- Mail username: `kavyaswamy16@gmail.com`
- Mail password: `gxwpqoluybcajerr`
- Database: `white_bus`
- Database user/password: `root` / `root`

## Sample Bus

| Field | Value |
| --- | --- |
| Bus name | WhiteBus Karnataka Express |
| Registration number | KA01WB1234 |
| Seats | 45 |
| AC | Yes |
| Sleeper | No |
| Runs on | Monday to Sunday |
| Image | https://images.unsplash.com/photo-1544620347-c4fd4a3d5957?w=400 |

## Route Stops, Times, And Prices

The `price` is the cumulative fare point for each district. The booking fare is the absolute difference between source price and destination price.

| No. | District | Time | Price Point |
| --- | --- | --- | --- |
| 1 | Bagalkot | 06:00 | 0 |
| 2 | Ballari | 07:30 | 120 |
| 3 | Belagavi | 08:00 | 240 |
| 4 | Bengaluru Rural | 09:30 | 360 |
| 5 | Bengaluru Urban | 10:00 | 480 |
| 6 | Bidar | 11:30 | 600 |
| 7 | Chamarajanagar | 12:00 | 720 |
| 8 | Chikkaballapur | 13:30 | 840 |
| 9 | Chikkamagaluru | 14:00 | 960 |
| 10 | Chitradurga | 15:30 | 1080 |
| 11 | Dakshina Kannada | 16:00 | 1200 |
| 12 | Davanagere | 17:30 | 1320 |
| 13 | Dharwad | 18:00 | 1440 |
| 14 | Gadag | 19:30 | 1560 |
| 15 | Hassan | 20:00 | 1680 |
| 16 | Haveri | 21:30 | 1800 |
| 17 | Kalaburagi | 22:00 | 1920 |
| 18 | Kodagu | 23:30 | 2040 |
| 19 | Kolar | 00:00 | 2160 |
| 20 | Koppal | 01:30 | 2280 |
| 21 | Mandya | 02:00 | 2400 |
| 22 | Mysuru | 03:30 | 2520 |
| 23 | Raichur | 04:00 | 2640 |
| 24 | Ramanagara | 05:30 | 2760 |
| 25 | Shivamogga | 06:00 | 2880 |
| 26 | Tumakuru | 07:30 | 3000 |
| 27 | Udupi | 08:00 | 3120 |
| 28 | Uttara Kannada | 09:30 | 3240 |
| 29 | Vijayapura | 10:00 | 3360 |
| 30 | Yadgir | 11:30 | 3480 |

## Example Fares

| From | To | Fare |
| --- | --- | --- |
| Bagalkot | Bengaluru Urban | 480 |
| Mysuru | Bagalkot | 2520 |
| Udupi | Yadgir | 360 |
| Dharwad | Mysuru | 1080 |

## Testing Steps

1. Start MySQL.
2. Run the project on `http://localhost:8081`.
3. Sign up and verify OTP.
4. Open `/book-bus`.
5. Choose any two different district names and a current/future date.
6. Search, select seats, and book.
