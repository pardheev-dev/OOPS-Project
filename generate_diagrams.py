"""
UML Diagram Generator for Hotel Reservation System
Generates Use Case, Class, Flowchart, and ER Diagrams
Requires: pip install graphviz
"""

from graphviz import Digraph
import os

# Create diagrams directory if it doesn't exist
DIAGRAMS_DIR = "diagrams"
if not os.path.exists(DIAGRAMS_DIR):
    os.makedirs(DIAGRAMS_DIR)

def generate_use_case_diagram():
    """Generate Use Case Diagram"""
    dot = Digraph(comment='Hotel Reservation System - Use Case Diagram')
    dot.attr(rankdir='LR', bgcolor='white')
    
    # Actors
    dot.node('Customer', 'Customer', shape='box', style='filled', fillcolor='lightblue')
    dot.node('Admin', 'Admin', shape='box', style='filled', fillcolor='lightgreen')
    
    # Use Cases
    with dot.subgraph(name='cluster_0') as c:
        c.attr(label='Hotel Reservation System', style='rounded', color='black')
        c.node('UC1', 'Search Available Rooms', shape='ellipse')
        c.node('UC2', 'Book Room', shape='ellipse')
        c.node('UC3', 'Cancel Booking', shape='ellipse')
        c.node('UC4', 'View Bookings', shape='ellipse')
        c.node('UC5', 'Process Payment', shape='ellipse')
        c.node('UC6', 'Generate Reports', shape='ellipse')
        c.node('UC7', 'Manage Customers', shape='ellipse')
        c.node('UC8', 'Manage Rooms', shape='ellipse')
        c.node('UC9', 'Change Billing Strategy', shape='ellipse')
    
    # Customer relationships
    dot.edge('Customer', 'UC1')
    dot.edge('Customer', 'UC2')
    dot.edge('Customer', 'UC3')
    dot.edge('Customer', 'UC4')
    
    # Admin relationships
    dot.edge('Admin', 'UC6')
    dot.edge('Admin', 'UC7')
    dot.edge('Admin', 'UC8')
    dot.edge('Admin', 'UC9')
    
    # Include/Extend relationships
    dot.edge('UC2', 'UC5', label='<<include>>', style='dashed')
    dot.edge('UC2', 'UC1', label='<<include>>', style='dashed')
    
    # Save diagram
    output_path = os.path.join(DIAGRAMS_DIR, 'UseCaseDiagram')
    dot.render(output_path, format='png', cleanup=True)
    print(f"✓ Use Case Diagram generated: {output_path}.png")

def generate_class_diagram():
    """Generate Class Diagram"""
    dot = Digraph(comment='Hotel Reservation System - Class Diagram')
    dot.attr(rankdir='TB', bgcolor='white')
    
    # Room hierarchy
    dot.node('Room', '''<<abstract>>
Room
--
- roomId: int
- price: double
- available: boolean
- roomType: String
--
+ getRoomDetails(): String
+ getPrice(): double
+ isAvailable(): boolean''', shape='record', style='filled', fillcolor='lightyellow')
    
    dot.node('SingleRoom', '''SingleRoom
--
--
+ getRoomDetails(): String''', shape='record', style='filled', fillcolor='lightcyan')
    
    dot.node('DoubleRoom', '''DoubleRoom
--
--
+ getRoomDetails(): String''', shape='record', style='filled', fillcolor='lightcyan')
    
    dot.node('SuiteRoom', '''SuiteRoom
--
--
+ getRoomDetails(): String''', shape='record', style='filled', fillcolor='lightcyan')
    
    # Inheritance
    dot.edge('SingleRoom', 'Room', arrowhead='empty', label='extends')
    dot.edge('DoubleRoom', 'Room', arrowhead='empty', label='extends')
    dot.edge('SuiteRoom', 'Room', arrowhead='empty', label='extends')
    
    # Customer
    dot.node('Customer', '''Customer
--
- customerId: int
- name: String
- email: String
- phone: String
--
+ toString(): String''', shape='record', style='filled', fillcolor='lightgreen')
    
    # Booking
    dot.node('Booking', '''Booking
--
- bookingId: int
- customer: Customer
- room: Room
- checkInDate: LocalDate
- checkOutDate: LocalDate
- totalAmount: double
- status: String
--
+ getNumberOfNights(): long''', shape='record', style='filled', fillcolor='lightpink')
    
    # Hotel
    dot.node('Hotel', '''Hotel
--
- hotelName: String
- address: String
- rooms: List<Room>
--
+ addRoom(Room): void
+ getAvailableRooms(): List<Room>
+ getOccupancyRate(): double''', shape='record', style='filled', fillcolor='lavender')
    
    # BookingManager
    dot.node('BookingManager', '''BookingManager
--
- bookings: Map<Integer,Booking>
- billingStrategy: BillingStrategy
--
+ bookRoom(...): Booking
+ cancelBooking(int): boolean
+ generateReport(): String''', shape='record', style='filled', fillcolor='wheat')
    
    # RoomFactory
    dot.node('RoomFactory', '''<<Factory>>
RoomFactory
--
--
+ createRoom(String,int): Room
+ createRoom(String,int,double): Room''', shape='record', style='filled', fillcolor='orange')
    
    # BillingStrategy
    dot.node('BillingStrategy', '''<<interface>>
BillingStrategy
--
--
+ calculateBill(...): double
+ getStrategyName(): String''', shape='record', style='filled', fillcolor='lightgray')
    
    dot.node('PerNightBilling', '''PerNightBilling
--
--
+ calculateBill(...): double''', shape='record', style='filled', fillcolor='lightblue')
    
    dot.node('SeasonalDiscountBilling', '''SeasonalDiscountBilling
--
--
+ calculateBill(...): double''', shape='record', style='filled', fillcolor='lightblue')
    
    # Strategy implementation
    dot.edge('PerNightBilling', 'BillingStrategy', arrowhead='empty', style='dashed', label='implements')
    dot.edge('SeasonalDiscountBilling', 'BillingStrategy', arrowhead='empty', style='dashed', label='implements')
    
    # Associations
    dot.edge('Booking', 'Customer', label='1', arrowhead='diamond')
    dot.edge('Booking', 'Room', label='1', arrowhead='diamond')
    dot.edge('Hotel', 'Room', label='*', arrowhead='diamond')
    dot.edge('BookingManager', 'Booking', label='*', arrowhead='diamond')
    dot.edge('BookingManager', 'BillingStrategy', label='1', arrowhead='open')
    dot.edge('RoomFactory', 'Room', style='dashed', label='creates')
    
    # Save diagram
    output_path = os.path.join(DIAGRAMS_DIR, 'ClassDiagram')
    dot.render(output_path, format='png', cleanup=True)
    print(f"✓ Class Diagram generated: {output_path}.png")

def generate_flowchart():
    """Generate System Flowchart"""
    dot = Digraph(comment='Hotel Reservation System - Flowchart')
    dot.attr(rankdir='TB', bgcolor='white')
    
    # Nodes
    dot.node('Start', 'Start', shape='ellipse', style='filled', fillcolor='lightgreen')
    dot.node('SearchRooms', 'Search\nAvailable Rooms', shape='box')
    dot.node('SelectRoom', 'Select Room\nand Dates', shape='box')
    dot.node('CheckAvail', 'Check Room\nAvailability', shape='diamond', style='filled', fillcolor='yellow')
    dot.node('SelectStrategy', 'Select Billing\nStrategy', shape='box')
    dot.node('CalcBill', 'Calculate\nTotal Bill', shape='box')
    dot.node('ConfirmBooking', 'Confirm\nBooking', shape='box')
    dot.node('LockRoom', 'Mark Room\nUnavailable', shape='box')
    dot.node('SaveData', 'Save Booking\nto File', shape='box')
    dot.node('GenerateReceipt', 'Generate\nReceipt', shape='box')
    dot.node('RoomNotAvail', 'Show Room\nNot Available', shape='box', style='filled', fillcolor='lightcoral')
    dot.node('End', 'End', shape='ellipse', style='filled', fillcolor='lightcoral')
    
    # Edges
    dot.edge('Start', 'SearchRooms')
    dot.edge('SearchRooms', 'SelectRoom')
    dot.edge('SelectRoom', 'CheckAvail')
    dot.edge('CheckAvail', 'SelectStrategy', label='Available')
    dot.edge('CheckAvail', 'RoomNotAvail', label='Not Available')
    dot.edge('RoomNotAvail', 'SearchRooms')
    dot.edge('SelectStrategy', 'CalcBill')
    dot.edge('CalcBill', 'ConfirmBooking')
    dot.edge('ConfirmBooking', 'LockRoom')
    dot.edge('LockRoom', 'SaveData')
    dot.edge('SaveData', 'GenerateReceipt')
    dot.edge('GenerateReceipt', 'End')
    
    # Save diagram
    output_path = os.path.join(DIAGRAMS_DIR, 'Flowchart')
    dot.render(output_path, format='png', cleanup=True)
    print(f"✓ Flowchart generated: {output_path}.png")

def generate_er_diagram():
    """Generate Entity-Relationship Diagram"""
    dot = Digraph(comment='Hotel Reservation System - ER Diagram')
    dot.attr(rankdir='LR', bgcolor='white')
    
    # Entities
    dot.node('Customer', '''Customer
--
PK: customerId
name
email
phone''', shape='record', style='filled', fillcolor='lightblue')
    
    dot.node('Room', '''Room
--
PK: roomId
roomType
price
available''', shape='record', style='filled', fillcolor='lightgreen')
    
    dot.node('Booking', '''Booking
--
PK: bookingId
FK: customerId
FK: roomId
checkInDate
checkOutDate
totalAmount
status''', shape='record', style='filled', fillcolor='lightyellow')
    
    dot.node('Hotel', '''Hotel
--
PK: hotelId
hotelName
address''', shape='record', style='filled', fillcolor='lavender')
    
    # Relationships
    dot.node('Makes', 'Makes', shape='diamond', style='filled', fillcolor='pink')
    dot.node('Has', 'Has', shape='diamond', style='filled', fillcolor='pink')
    dot.node('Contains', 'Contains', shape='diamond', style='filled', fillcolor='pink')
    
    # Edges
    dot.edge('Customer', 'Makes')
    dot.edge('Makes', 'Booking', label='1:N')
    dot.edge('Room', 'Has')
    dot.edge('Has', 'Booking', label='1:N')
    dot.edge('Hotel', 'Contains')
    dot.edge('Contains', 'Room', label='1:N')
    
    # Save diagram
    output_path = os.path.join(DIAGRAMS_DIR, 'ERDiagram')
    dot.render(output_path, format='png', cleanup=True)
    print(f"✓ ER Diagram generated: {output_path}.png")

def main():
    """Generate all diagrams"""
    print("Generating UML Diagrams for Hotel Reservation System...")
    print("=" * 60)
    
    try:
        generate_use_case_diagram()
        generate_class_diagram()
        generate_flowchart()
        generate_er_diagram()
        
        print("=" * 60)
        print("✓ All diagrams generated successfully!")
        print(f"✓ Diagrams saved in '{DIAGRAMS_DIR}' folder")
    except Exception as e:
        print(f"Error generating diagrams: {e}")
        print("\nNote: Make sure graphviz is installed:")
        print("  pip install graphviz")
        print("  And install Graphviz system package from: https://graphviz.org/download/")

if __name__ == "__main__":
    main()
