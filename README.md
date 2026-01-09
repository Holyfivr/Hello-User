# <center> HELLO USER!  
### ADMIN PASSWORD: java25  (If this ever turns public, this will obviously be changed)

##  What is this?

This is a school project where the assignment was to build a simple web application displaying a list of members from a database, with the ability to add and remove members from the list.

# The Order of the Black Hand
I decided to take the project a bit further and create a fun, medieval-themed hero management system called **The Order of the Black Hand**.
The app simulates a guild registry where you can manage heroes, hire them for dangerous missions, and keep track of fallen champions. 
The user interacts with a guild notice board to view heroes, hire them for quests, and see who has fallen in battle.

The app lets you:
- View all available heroes in your guild
- Hire heroes for missions (for a price in gold coins)
- View heroes who fell in battle in the *Memorial of fallen champions*
- Manage the roster as an admin (add/remove heroes)


## How it works
When you first load the app, you see the guild's **notice board**, displaying a message that there are heroes for hire.
In the menu at the top-left (a sidebar which can be "pulled out") there are two options to select from.

- Noticeboard (the page you start on)
- Our Heroes (the list of available heroes)


 **Our Heroes** Browse all living heroes in the guild. Each hero has:
   - Name
   - Class (their specialization)
   - Skill level (from Novice to Legend)
   - A "Hire" button

 **Memorial of Fallen Champions** 
At the bottom of the heroes list, there is a link to the memorial of fallen champions. A list honoring those who died in battle.
The list shows name, skill level, class, and the monster that defeated them.

### Hiring a hero
Click "Hire" on any hero, and you'll see:
- The hero's skill level
- Mission cost (higher skill = higher price)
- A dropdown to pick what they should hunt (wolves, goblins, dragons, etc.)

The app tracks your gold in a little gold sack icon at the top. If you don't have enough gold, you can't hire anyone. 
When you do hire someone, they might succeed... or they might not return. 
Heroes who fall in battle are moved to the memorial and removed from the active roster (using localStorage to track this).

*Hint: if you run out of gold, you can enter dev-tools and delete the "goldAmount" item from localStorage to reset your gold!
When you reload the site, the script.js will look for any existing value in the localstorage, and if it doesn't find any,
it will give you new starting gold.*

### For admins (requires login)
Click the "Login" button and enter the admin password. Once logged in:
- You can **add new heroes** to the guild (name, class, skill level)
- You can **remove heroes** from the roster
- You see a logout button to exit admin mode

Login is handled through Firebase Authentication, and the session is stored so you stay logged in even if you refresh the page.

## Tools used
**Backend:**
- Java 21
- Spring Boot 3.5.7
- Spring Web (REST controllers)
- Thymeleaf (server-side templates)
- Firebase Realtime Database (via REST API)

**Frontend:**
- HTML5 + Thymeleaf templates
- JavaScript
- CSS3
- Bootstrap 5 (modals and utility classes)
- Google Fonts (IM Fell English for that old-timey feel)

**Data storage:**
- Firebase Realtime Database for hero data
- Browser localStorage for gold tracking and fallen hero status

<hr>

## <center>Preview</center>

| Home page | Roster of champions |
|:---:|:---:|
| ![Open Ruleset](/preview/home.png) | ![Create Backup](/preview/roster.png) |

| Admin page | Send on mission |
|:---:|:---:|
| ![Edit Characters](/preview/admin.png) | ![Edit All Characters](/preview/mission.png) |

| Defeat screen | Win screen |
|:---:|:---:|
| ![Edit Items](/preview/defeat.png) | ![Edit All Items](/preview/win.png) |

| Memorial  | 
|:---:|
| ![Save Ruleset](/preview/memorial.png) |
<hr>



## Running the project

### Requirements
- Java 21 (I think 17 will do tbh, but I used 21)
- Maven

- Either a:
  - A Firebase Database (or if it's still public, use the existing one *(but you're not getting the password)*)
  - Local database (JSON, CSV, etc) - You will need to modify the code to do this

### Setup

1. **Clone the repo:**

2. **Configure Firebase:**
    If you plan on building your own version, create a Firebase project and set up the Realtime Database and Authentication.
    Alternatively change storage method to a local version (even a CSV file would do)

3. **Build and run:**

4. **Open in browser:**
   Navigate to `http://localhost:8080`


## Notes

**This is a school project**, so security is basic:
- Admin email is hardcoded in the source code
- API keys are visible in the code (but you need a password to write or delete stuff in the database)
- localStorage is used for game state (which can be edited by using your browsers devtools (AND THAT'S FINE!))

## Takaway from doing this project - what I've learned 

- **Spring Boot**  
    - MVC architecture is new to me, so this has been a challenge. But I do feel that I've learned a lot.

- **Firebase integration** 
    - Using Firebase in java is new to me. I've used it in JS before, but java was a new experience.

- **Session management** 
    - Idtokens and playing around in localstorage has been a fun experience.

- **Thymeleaf**
    - I'm gonna be honest. I'm not a fan of thymeleaf. I find the syntax to be unintuitive. But I do understand, and appreciate, it's purpose.

