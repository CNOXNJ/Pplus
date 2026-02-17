      *& DOS 01
      *01  CONTINUING-EDUCATION-SEGMENT.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                                 
      *================================================================*
      *  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION                  
      *  ENH905  XXXX   2008            LICENSING AND APPOINTMENTS              
      * 104698    01/12/2011  SHK    INSTALL BASE SYSTEM 09.1.0        *  104698
      *================================================================*
           05  CEU-SEGMENT-KEY.
               10  MSTR-COMPANY-CODE    PIC X(3).
               10  MSTR-AGENT-ID        PIC X(10).
               10  STATE-CODE           PIC X(3).
               10  PRODUCT-TRAINING     PIC X(6).
               10  CEU-EFFECTIVE-DATE.
                   15  CEU-EFF-YYYY     PIC 9(4).
                   15  CEU-EFF-MM       PIC 9(2).
                   15  CEU-EFF-DD       PIC 9(2).
               10  CEU-EFFECTIVE-DATE-R REDEFINES
                     CEU-EFFECTIVE-DATE PIC 9(8).
           05  CEU-SEGMENT-DATA.
               10  CEU-EXPIRATION-DATE.
                   15  CEU-EXPY-YYYY    PIC 9(4).
                   15  CEU-EXPY-MM      PIC 9(2).
                   15  CEU-EXPY-DD      PIC 9(2).
               10  CEU-EXPIRATION-DATE-R  REDEFINES
                     CEU-EXPIRATION-DATE  PIC 9(8).
               10  COURSE-HOURS           PIC 9(3).
               10  LAST-CHANGE-OPERATOR   PIC X(8).
               10  LAST-CHANGE-DATE.
                   15  LAST-CHANGE-YYYY   PIC 9(4).
                   15  LAST-CHANGE-MM     PIC 9(2).
                   15  LAST-CHANGE-DD     PIC 9(2).
               10  LAST-CHANGE-DATE-R REDEFINES
                   LAST-CHANGE-DATE       PIC 9(8).
               10  USER-AREA              PIC X(60).
               10  TIME-STAMP             PIC X(26).
      *** SHK *** 01/12/2011 ************************ START ***********   104698
               10  COURSE-NUMBER          PIC X(20).                      104698
      *** SHK *** 01/12/2011 ************************ END   ***********   104698
