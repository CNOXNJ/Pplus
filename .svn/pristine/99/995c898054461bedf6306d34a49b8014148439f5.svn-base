      *& DOS 01
000200*01  ADVANCE-FILE-RECORD.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                        *
      *================================================================*
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
      * -------- ----- ----  ------------------------------------------*
      *================================================================*
001100     05  ADVANCE-KEY.
001200         10  COMPANY-CODE                 PIC X(3).
001300         10  POLICY-NUMBER                PIC X(15).
001400         10  PRODUCER-GROUP-CODE          PIC X(02).
               10  LEVEL1-AGENT-ROLE-CODE       PIC X(02).
               10  LEVEL1-AGENT-NUMBER.
                   15  LEVEL1-AGENT-ID          PIC X(10).
                   15  LEVEL1-AGENT-PROFILE     PIC X(03).
001600         10  AGENT-NUMBER.
001700             15  AGENT-ID                 PIC X(10).
001800             15  AGENT-PROFILE            PIC X(03).
001900         10  COVERAGE-SEQUENCE-NO         PIC X(02).
002000         10  ADVANCE-EFFECTIVE-DATE.
002100             15  ADVANCE-EFFECTIVE-YYYY   PIC 9(4).
002200             15  ADVANCE-EFFECTIVE-MM     PIC 99.
002300             15  ADVANCE-EFFECTIVE-DD     PIC 99.
002310         10  ADVANCE-EFFECTIVE-DATE-R     REDEFINES
002320             ADVANCE-EFFECTIVE-DATE       PIC 9(8).
002400     05  ADVANCE-INFO.
002500         10  INITIAL-ADVANCE-AMOUNT       PIC S9(9)V99 COMP-3.
002600         10  OFFSET-RECOUP-TOTAL          PIC S9(9)V99 COMP-3.
002700**** ALSO KNOWN AS INTERIM RECOUPMENT DATE.
002800         10  SCHEDULED-RECOUPMENT-DATE.
002900             15  SCHEDULED-RECOUP-YYYY    PIC 9(4).
003000             15  SCHEDULED-RECOUP-MM      PIC 99.
003100             15  SCHEDULED-RECOUP-DD      PIC 99.
003110         10  SCHEDULED-RECOUPMENT-DATE-R  REDEFINES
003120             SCHEDULED-RECOUPMENT-DATE    PIC 9(8).
003200**** ALSO KNOWN AS ULTIMATE RECOUPMENT DATE.
003300         10  ADVANCE-TO-DATE.
003400             15  ADVANCE-TO-YYYY          PIC 9(4).
003500             15  ADVANCE-TO-MM            PIC 99.
003600             15  ADVANCE-TO-DD            PIC 99.
003610         10  ADVANCE-TO-DATE-R            REDEFINES
003620             ADVANCE-TO-DATE              PIC 9(8).
003700         10  USER-AREA-1                  PIC X(60).
003800         10  FILLER                       PIC X(59).
