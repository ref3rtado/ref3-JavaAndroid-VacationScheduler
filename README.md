# D308 - Vacation Scheduling App
#### Robert Furtado

## Purpose
This Android application is used for scheduling vacations with a specified date range, and scheduling 
excursiosn that occur within the established date range. The user has the ability to trigger alerts 
on the vacation's start and end date, as well as the date of which a vacation's exursion begins. 

Additionally, a sharing feature allows the user to send the vacation details (Name, date range, and accomodations) 
to others to make it easier to coordinate.

## Instructions
#### Adding a Vacation
+ From the home page, select the 'Add Vacation' buton on the bottom of the screen.
+ On the following screen enter the following information (NOTE: All fields are required)
++ Title 
++ Accommodation
++ Start Date
++ End Date
+++ NOTE: The End Date MUST occur after the Start Date
+ Optionally, you can enable alerts on the Vacation's start date and end date by selecting the 'Notify Me' switch.
++ NOTE: Alerts will trigger at 9:00AM Local time. If the vacation was created on the current date after 9AM, it will automatically trigger.
+ Select 'Save' to save your vacation, or select 'Cancel' to discard and return to the home page.
+ To view the details of the vacation, either click on the vacation row, or select the kebab menu icon and select 'View Details'

#### Editing a Vacation
+ From the home page, click on the vacation row, or select the kebab icon -> 'View Details'
+ Select the pencil icon on the top right of the screen.
+ Make any desired modifications to the fields, then hit save. 
++ To discard changes, hit cancel. The vacation will simply revent to it's previous settings.

#### Deleting a Vacation
+ From the Vacation Details page, select the 'DELETE' button on the top left of the screen.
++ NOTE: Any excursions tied to the vacaiton must be deleted prior to deleting the vacation.

#### Sharing a Vacation
+ From the Home Page, select the kebab menu icon, then select 'Share'

#### Adding an Excursion
+ From the Vacation Details page, select the 'Add Excursion' button on the bottom of the screen. 
+ On the following screen enter the following information (NOTE: All fields are required)
++ Title
++ Date
+++ NOTE: The selected date MUST fall within the vacation date range.
+ Optionall, enable notifications on the Excursions date.
+ Select 'Save'

#### Editing an Excursion
+ From the Vacation Details page, select the kebab menu icon on the row of the excursion you wish to edit.
+ Select 'Edit'
+ Make any necessary modification, then select 'Save'

#### Deleting an Excursion
+ From the Vacation Details page, select the kebab menu icon on the row of the excursion you wish to delete. 
+ Select 'Delete'


## Additional Information
#### Android version: 16 (Baklava) | API Level 36
#### Min SDK: 33
#### https://gitlab.com/wgu-gitlab-environment/student-repos/rfurta6/d308-mobile-application-development-android/-/tree/working_branch?ref_type=heads
