      *& DOS 01
      *01  FINRA-LICENSE-SEGMENT.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                                                                                                                                          *
      *================================================================*
      *  ENH #   NAME  YEAR            ENHANCEMENT DESCRIPTION         *
      *  ENH905  2135   2008           LICENSING AND APPOINTMENTS      *
      *================================================================*
           05  FINRA-SEGMENT-KEY.
               10  MSTR-COMPANY-CODE     PIC X(3).
               10  MSTR-AGENT-ID         PIC X(10).
               10  STATE-CODE            PIC X(3).
               10  FINRA-SERIES-CODE     PIC 9(2).
               10  FINRA-TERM-DATE.
                   15  FINRA-TERM-YYYY   PIC 9(4).
                   15  FINRA-TERM-MM     PIC 9(2).
                   15  FINRA-TERM-DD     PIC 9(2).
               10  FINRA-TERM-DATE-R REDEFINES
                       FINRA-TERM-DATE   PIC 9(8).
           05  FINRA-SEGMENT-DATA.
               10  LICENSE-NUMBER        PIC X(20).
               10  FINRA-EFF-DATE.
                   15  FINRA-EFF-YYYY    PIC 9(4).
                   15  FINRA-EFF-MM      PIC 9(2).
                   15  FINRA-EFF-DD      PIC 9(2).
               10  FINRA-EFF-DATE-R      REDEFINES
                       FINRA-EFF-DATE    PIC  9(8).
               10  FINRA-TERM-REASON-CODE 
                                         PIC X(2).
               10  LAST-CHANGE-OPERATOR  PIC X(8).
               10  LAST-CHANGE-DATE.
                   15  LAST-CHANGE-YYYY  PIC 9(4).
                   15  LAST-CHANGE-MM    PIC 9(2).
                   15  LAST-CHANGE-DD    PIC 9(2).
               10  LAST-CHANGE-DATE-R REDEFINES
                   LAST-CHANGE-DATE  PIC 9(8).
               10  USER-AREA             PIC X(60).
               10  TIME-STAMP            PIC X(26).
