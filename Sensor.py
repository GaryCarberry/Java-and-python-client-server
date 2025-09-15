import time;
import socket
from sense_emu import SenseHat


red=(255,0,0) #various values of an rgb led that decide what colour can be produced
green=(0,255,0) # each values correspond as follows (red,green,blue)
blue=(0,0,255)
white=(255,255,255)
black=(0,0,0)
brown = (125,75,50)

sense=SenseHat()
humidStore=[]
tempStore=[]

def Temperature() -> object:
    
    
    while len(readings) < 10: # Collect 10 readings
        temperature = sense.temperature # Get the temperature from the Sense HAT
        temperature = round(temperature, 2) # Round the temperature to 2 decimal places
                
        print(f"Temperature: {temperature}°C") # Print the temperature to the console
        
        # Display temperature message on Sense HAT based on ranges
        if temperature > 22: # If temperature is above 22 Celsius
            sense.show_message("Too hot", text_colour = red, back_colour = grey, scroll_speed = 0.1) # Display "Too hot" on the Sense HAT
        elif temperature >= 15 and temperature <= 22: # If temperature is between 15 Celsius and 22 Celsius
            sense.show_message("Comfortable", text_colour = orange, back_colour = grey, scroll_speed = 0.1) # Display "Comfortable" on the Sense HAT
        else: # If temperature is below 15 Celsius
            sense.show_message("Cold", text_colour = blue, back_colour = grey, scroll_speed = 0.1) # Display "Cold" on the Sense HAT
            
        readings.append(temperature) # Append the reading to the list
    
        
    print(f"\nLast 10 readings: {tempStore}\n") # Print the list of the last 10 readings
    return readings # Return the list of temperature readings
       
def humid():#function for humidity sensor
    humidStore=[]
    while len(humidStore) < 10: # Collect 10 readings
        humidity = sense.humidity # Get the humidity from the Sense HAT
        humidity = round(humidity, 2) # Round the humidity to 2 decimal places
                    
        print(f"Humidity: {humidity}%") # Print the humidity to the console
        
        # Display humidity message on Sense HAT based on ranges
        if humidity > 65: # If humidity is above 65 percent
            sense.show_message("Oppressive", text_colour = red, back_colour = brown, scroll_speed = 0.1) # Display "Oppressive" on the Sense HAT
        elif humidity >= 55 and humidity <= 65: # If humidity is between 55 percent and 65 percent
            sense.show_message("Sticky", text_colour = orange, back_colour = brown, scroll_speed = 0.1) # Display "Sticky" on the Sense HAT
        else: # If humidity is below 55 percent
            sense.show_message("Dry", text_colour = blue, back_colour = brown, scroll_speed = 0.1) # Display "Dry" on the Sense HAT
            
        humidStore.append(humidity) # Append the reading to the list
        #time.sleep(5) # Wait 5 seconds before taking the next reading
        
    print(f"\nlast 10 Readings are as follows : {humidStore}\n") # Print the list of the last 10 readings
    return humidStore # Return the list of humidity readings
   
def startServer() -> object:
    serverObject = socket.socket() #creating our server
    print(type(serverObject))
    print('Hello')
    #server = socket.gethostname() #for testing purposes
    #print(server) #name of computer...

    port = 2003

    serverObject.bind(('192.168.8.150', port))# setting up server
    print("waiting for connection....")

    serverObject.listen(5)
    return serverObject
 
def correspondWithClient(serverObject) -> object:
    client,addr = serverObject.accept()
    print("Got a connection from " + str(addr))
    data=client.recv(1)
    menu=data.decode("utf-8")
    
    print(type(menu))
    print(menu)
    data= ""
   
    if menu=="1":  
        humidity = humid()
        for n in humidity:
            data += str(n) +" "
           
    elif menu=="2":
       
        temperature=temperature()
        for n in temperature:
            data += str(n) +" "
        print(" numbers are: ",data)
       
    client.send(data.encode())
    print(type(client))

    time.sleep(1)
    return client

def stopServer(client) -> None:
    client.close()
    #serverObject.close()

if __name__ == '__main__':
    serverObject = startServer()
    while True:
        client = correspondWithClient(serverObject)
        stopServer(client)
    serverObject.close() 


    port = 2003

    serverObject.bind(('192.168.8.150', port))# setting up server
    print("waiting for connection....")

    serverObject.listen(5)
    return serverObject
 
def correspondWithClient(serverObject) -> object:
    client,addr = serverObject.accept()
    print("Got a connection from " + str(addr))
    data=client.recv(1)
    menu=data.decode("utf-8")
    
    print(type(menu))
    print(menu)
    data= ""
   
    if menu=="1":  
        humidity = humid()
        for n in humidity:
            data += str(n) +" "
           
    elif menu=="2":
       
        temperature=temperature()
        for n in temperature:
            data += str(n) +" "
        print(" numbers are: ",data)
       
    client.send(data.encode())
    print(type(client))

    time.sleep(1)
    return client

def stopServer(client) -> None:
    client.close()
    #serverObject.close()

if __name__ == '__main__':
    serverObject = startServer()
    while True:
        client = correspondWithClient(serverObject)
        stopServer(client)
    serverObject.close() 

