      *& DOS 01
      *01  COUNTY-APPOINTMENT-SEGMENT.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                                                                                                                                          *
      *================================================================*
      *  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION                                                                                                    *
      *  ENH905  2135   2008            LICENSING AND APPOINTMENTS                                                                                               *
      *================================================================*
           05  COUNTY-APPT-SEGMENT-KEY.
               10  MSTR-COMPANY-CODE      PIC X(3).
               10  MSTR-AGENT-ID          PIC X(10).
               10  STATE-CODE             PIC X(3).
               10  STATUTORY-COMPANY-CODE PIC X(3).
               10  APPOINTMENT-TYPE        PIC X.
                   88  FIRM-APPT                 VALUE 'F'.
                   88  SUBSIDIARY-APPT           VALUE 'S'.
                   88  INDIVIDUAL-APPT           VALUE 'I'.
                   88  INDIVIDUAL-BROKER-APPT
                                                 VALUE 'B' .
                   88  CORPORATE-BROKER-APPT
                                                 VALUE 'C'.
                   88  INDIVDIUAL-GA-APPT        VALUE 'G'.
                   88  CORPORATE-GA-APPT         VALUE 'H'.
               10  COUNTY-CODE                   PIC X(6).
               10  COUNTY-TERM-DATE.
                   15  COUNTY-TERM-YYYY          PIC 9(4).
                   15  COUNTY-TERM-MM            PIC 9(2).
                   15  COUNTY-TERM-DD            PIC 9(2).
               10  COUNTY-TERM-DATE-R REDEFINES
                      COUNTY-TERM-DATE           PIC 9(8).
           05  COUNTY-APPT-DATA.
               10  COUNTY-STATUS                 PIC X.
                   88  VALID-COUNTY-STATUS       VALUE 'P' 'A' 'T'.
                   88  PENDING-STATUS            VALUE 'P'.
                   88  ACTIVE-STATUS             VALUE 'A'.
                   88  TERMINATED-STATUS         VALUE 'T'.
               10  COUNTY-EFF-DATE.
                   15  COUNTY-EFF-YYYY           PIC 9(4).
                   15  COUNTY-EFF-MM             PIC 9(2).
                   15  COUNTY-EFF-DD             PIC 9(2).
               10  COUNTY-EFF-DATE-R          REDEFINES
                     COUNTY-EFF-DATE             PIC 9(8).
               10  COUNTY-TERM-REASON-CODE       PIC X(2).
               10  LAST-CHANGE-OPERATOR          PIC X(8).
               10  LAST-CHANGE-DATE.
                   15  LAST-CHANGE-YYYY          PIC 9(4).
                   15  LAST-CHANGE-MM            PIC 9(2).
                   15  LAST-CHANGE-DD            PIC 9(2).
               10  LAST-CHANGE-DATE-R REDEFINES
                       LAST-CHANGE-DATE          PIC 9(8).
               10  USER-AREA                     PIC X(60).
               10  TIME-STAMP                    PIC X(26).
