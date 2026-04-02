## Section B

#### B.1
+ 2/18 (cmt7) Added F.End activities that allow users to add, update, delete vacations
+ 2/23 (COMPLETE) Added Foreign Key constraint to prevent vacations from being deleted when they contain an excursion.

#### B.2
+ 2/18 (cmt7) F.End activities include fields to display Vacation Title, Accommodation, start/end date
+ 2/20 (COMPLETE) Created B.End Entity and F.End Fields for Vacation's Title, Accommodation, start/end date. Created AppDatabase file that expects operates with Vacation Entity.
+ 2/21 (Revision) Fixed Getter/Setter naming convention

#### B.3
+ 2/18 (cmt7) F.End activities use DatePicker to enforce correct date format
+ 2/21 (cmt8) Created Dao, and repository methods to add/edit/delete Vacations. WIP: Update recylcerView with LiveDAta.
+ 2/22 (cmt9) Added validation during AddVacation activity
+ 2/22 (cmt10) Added ability to save vacations. Minor styling modifications.
+ 2/23 (cmt11) Added ability to edit or delete existing vacations. Minor styling modification.
+ 2/25 (cmt14) Added ability to delete excursions associated with vacations.
+ 2/25 (cmt15) Added ability to edit excursions associated with a vacation.
+ 2/27 (cmt16) Alerts trigger when saving a vacation (30 second delay). WIP on triggering day of vacation.
+ 2/28 (cmt17) Alerts trigger on vacation start and end dates at 9:00am local or retroactive if new.
+ 3/1 (COMPLETE) Added share functionality. Fixed issue where creating duplicate alerts invalidated the alert for StartDate

#### B.4
+ 2/21 (COMPLETE) Fields for Excursion Title and Date are now implemented in F.End Fields and B.End Entities.

#### B.5
+ 2/18 (cmt7) F.End activities use DatePicker to enforce correct date format
+ 2/24 (cmt12) Modify AddExcursion Activity, layout, Excursion DAO, Repository. Added validation for Excursion dates.
+ 2/25 (cmt13) Added save NEW Excursion functionality and additional validation to catch entity before committing to db.
+ 2/25 (cmt14) Added ability to Delete existing excursions.
+ 2/25 (cmt15) Added ability to edit existing excursions.
+ 3/1 (COMPLETE) Added alerting feature for excursions

## Section C
+ 2/14 (cmt1) Added main UI and layouts for vacation entities on main UI
+ 2/14 (cmt2) Fixed issues with RecyclerView, added drop menu to share and view vacation detail.
+ 2/15 (cmt3) Changed drop menu icon. Added java for MainActivity functionality. 
+ 2/15 (cmt4) Set up layout for VacationDetail UI, added styling to recyclerView to visually separate items. 
+ 2/16 (cmt5) Set up Java for VacationDetailsActivity. Added navigation between Main -> Details activities. Added additional styling.
+ 2/16 (cmt6) Added layouts for Adding and Editing Vacations/Excursions
+ 2/18 (cmt7) Changed Delete Vacation button to be more descriptive. Added Add/Edit activities. Changed date fields to use DatePicker.
+ 2/18 (COMPLETE) Completed navigation between all activities including:
    Home Screen (w/list of vacations)

    Vacation Details (w/list of associated excursions + excursion details)

    Screens to add new vacations/excursions and edit existing vacations/excursions

    Backwards navigation done by either completing activity or using gesture controls. 

## Section D (Not graded in gitlab)
+ 2/13 Added first version of storyboard concept
+ 3/1 Added revised storyboard

## Additional
+ 2/12 Re-initialized project structure
+ 2/20 Implemented Room dependencies into build.gradle
+ 2/20 Create abstract AppDatabase class extending RoomDatabase
+ 2/22 Resolved null pointer exception
+ 2/26 Added new Boolean column for persisting notification status. Added styling show the user can quickly see if a Vacation/Excursion will send an alert.