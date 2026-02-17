      *& DOS 01
000200*01  PAY-FREQUENCY-CONTROL-FILE.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                        *
      *================================================================*
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
      * -------- ----- ----  ------------------------------------------*
      *  ENH1.5  KLP  10/02  DATA INTEGRITY                            *
      * ENH669 CT04962 2/07  ADD TEMPLATE FUNCTIONALITY; PAY FREQUENCY *
      *                                                                *
      *================================================================*
001300     05  PFCF-KEY.
001400         10  COMPANY-CODE                 PIC X(03).
001500         10  FREQUENCY-CODE               PIC X(02).
001600     05  PFCF-DATA.
001700         10  FREQUENCY-CATEGORY           PIC X(01).
001800             88 STANDARD-FREQUENCY    VALUE '1'.
001900             88 DAYS-INCREMENT        VALUE '2'.
002000             88 CALENDAR-APPOINTMENTS VALUE '3'.
002100         10  FREQUENCY-VALUE              PIC X(02).
002200             88  STANDARD-FREQUENCY-VALUES
002300***                 VALUE 'W ' 'B ' 'S ' 'M ' 'Q '.
002310               VALUE 'W ' 'B ' 'S ' 'M ' 'Q ' 'D '.
002320             88  DAILY-FREQUENCY           VALUE 'D '.
002400             88  WEEKLY-FREQUENCY          VALUE 'W '.
002500             88  BIWEEKLY-FREQUENCY        VALUE 'B '.
002600             88  SEMI-MONTHLY-FREQUENCY    VALUE 'S '.
002700             88  MONTHLY-FREQUENCY         VALUE 'M '.
002800             88  QUARTERLY-FREQUENCY       VALUE 'Q '.
002900             88  DAYS-INCREMENT-VALUES
003000                    VALUE '01' THRU '99'.
003100             88 CALENDAR-APPOINTMENTS-VALUES
003200                    VALUE '01' THRU '31'.
003300         10  FREQUENCY-DAY-RANGE          PIC 9(02).
003400         10  CALENDAR-ELECTED-DATES.
003500             15  ELECTED-DATE-1           PIC 9(02).
003600             15  ELECTED-DATE-2           PIC 9(02).
003700             15  ELECTED-DATE-3           PIC 9(02).
003800             15  ELECTED-DATE-4           PIC 9(02).
003900             15  ELECTED-DATE-5           PIC 9(02).
004000         10  NEXT-PAY-DATE.
004100             15  NEXT-PAY-YYYY            PIC 9(04).
004200             15  NEXT-PAY-MM              PIC 9(02).
004300             15  NEXT-PAY-DD              PIC 9(02).
004310         10  NEXT-PAY-DATE-R
004320             REDEFINES NEXT-PAY-DATE      PIC 9(08).
004400         10  USE-COUNTER                  PIC S9(04) COMP.
004500         10  THIS-MAKES-50-BYTES          PIC X(20).
               10  TIME-STAMP                   PIC X(26).              ENH1.5
               10  CALENDAR-APPOINTED-AREA  OCCURS 104 TIMES.           ENH669
                   15  CALENDAR-APPOINTED-DATE.                         ENH669
                       20  CALENDAR-APPOINTED-YYYY        PIC 9(4).     ENH669
                       20  CALENDAR-APPOINTED-MM          PIC 9(2).     ENH669
                       20  CALENDAR-APPOINTED-DD          PIC 9(2).     ENH669
                   15  CALENDAR-APPOINTED-DATE-R                        ENH669
                       REDEFINES CALENDAR-APPOINTED-DATE  PIC 9(8).     ENH669
               10  FILLER                       PIC X(24).              ENH669
