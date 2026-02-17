      *& DOS 01
      *01  APPOINTMENT-LOA-SEGMENT.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                                 
      *================================================================*
      *  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION                  
      *  ENH905  2135   2008            LICENSING AND APPOINTMENTS              
      * 104698    01/12/2011  SHK    INSTALL BASE SYSTEM 09.1.0        *  104698
      *================================================================*
           05  APPT-ALOA-KEY.
               10  MSTR-COMPANY-CODE       PIC X(3).
               10  MSTR-AGENT-ID           PIC X(10).
               10  STATE-CODE              PIC X(3).
               10  STATUTORY-COMPANY-CODE  PIC X(3).
               10  APPOINTMENT-TYPE        PIC X.
                   88  FIRM-APPT           VALUE 'F'.
                   88  SUBSIDIARY-APPT     VALUE 'S'.
                   88  INDIVIDUAL-APPT     VALUE 'I'.
                   88  INDIVIDUAL-BROKER-APPT
                                           VALUE 'B'.
                   88  CORPORATE-BROKER-APPT
                                           VALUE 'C'.
                   88  INDIVDIUAL-GA-APPT  VALUE 'G'.
                   88  CORPORATE-GA-APPT   VALUE 'H'.
               10  ALOA-CODE               PIC X(3).
               10  ALOA-TERMINATION-DATE.
                   15      ALOA-TERM-YYYY          PIC 9(4).
                   15      ALOA-TERM-MM            PIC 9(2).
                   15      ALOA-TERM-DD            PIC 9(2).
               10  ALOA-TERMINATION-DATE-R REDEFINES
                         ALOA-TERMINATION-DATE       PIC 9(8).
           05  APPT-ALOA-DATA.
               10  ALOA-EFFECTIVE-DATE.
                   15  ALOA-EFF-YYYY               PIC 9(4).
                   15  ALOA-EFF-MM                 PIC 9(2).
                   15  ALOA-EFF-DD                 PIC 9(2).
               10  ALOA-EFFECTIVE-DATE-R          REDEFINES
                         ALOA-EFFECTIVE-DATE       PIC 9(8).
               10  ALOA-APPT-STATUS                PIC X.
                   88  PENDING-STATUS              VALUE 'P'.
                   88  ACTIVE-STATUS               VALUE 'A'.
                   88  TERMINATED-STATUS           VALUE 'T'.
               10  ALOA-TERMINATION-REASON         PIC X(2).
               10  LAST-CHANGE-OPERATOR            PIC X(8).
               10  LAST-CHANGE-DATE.
                   15  LAST-CHANGE-YYYY            PIC 9(4).
                   15  LAST-CHANGE-MM              PIC 9(2).
                   15  LAST-CHANGE-DD              PIC 9(2).
               10  LAST-CHANGE-DATE-R REDEFINES
                       LAST-CHANGE-DATE            PIC 9(8).
               10  USER-AREA                       PIC X(60).
               10  TIME-STAMP                      PIC X(26).
      *** SHK *** 01/12/2011 ************************ START ***********   104698
               10  LOA-RENEWAL-DT                  PIC X(10).             104698
      *** SHK *** 01/12/2011 ************************ END   ***********   104698
               