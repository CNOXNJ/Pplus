      *& DOS 01
000200*01  AGENCY-MASTER-RECORD.
      *================================================================*
      *                  COPYBOOK MODIFICATIONS                        *
      *================================================================*
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
      * -------- ----- ----  ------------------------------------------*
      * BASE   Z000807 3/02  REMOVE ALTERNATE ADDRESS INFO.            *
      * ENH1.5 KLP    10/02  DATA INTEGRITY                            *
      * TB5487 CNO9JH 07/25  CP PREMIERE PARTNERS PROVISIONING         *
      *================================================================*
001300     05  AGENCY-KEY.
001400         10  COMPANY-CODE                PIC X(3).
001500         10  AGENCY-NUMBER               PIC X(6).
001600         10  FILLER-NINES                PIC X(8).
001700     05  EFFECTIVE-DATE.
001800         10  EFFECTIVE-YYYY              PIC 9(4).
001900         10  EFFECTIVE-MM                PIC 99.
002000         10  EFFECTIVE-DD                PIC 99.
002010     05  EFFECTIVE-DATE-R                REDEFINES
002020         EFFECTIVE-DATE                  PIC 9(8).
002100     05  TERMINATION-DATE.
002200         10  TERMINATION-YYYY            PIC 9(4).
002300         10  TERMINATION-MM              PIC 99.
002400         10  TERMINATION-DD              PIC 99.
002410     05  TERMINATION-DATE-R              REDEFINES
002420         TERMINATION-DATE                PIC 9(8).
002500     05  LAST-CHANGE-OPERATOR            PIC X(8).
002600     05  AGENCY-TYPE                     PIC X.
002700     05  AGENCY-STATE                    PIC X(3).
002800     05  MANAGEMENT-AGENT                PIC X(10).
002900     05  ADVANCE-INTEREST-RATE-CODE      PIC X(2).
003000         88  NO-INTEREST-ON-ADVANCES     VALUE SPACES.
003100     05  SECONDARY-INTEREST-RATE-CODE    PIC X(2).
003200         88  NO-INTEREST-ON-SECONDARY    VALUE SPACES.
003300     05  AGENCY-NAME                     PIC X(80).
003400     05  AGENCY-ADDRESS.
003500         10  ADDRESS-LINE-1              PIC X(35).
003600         10  ADDRESS-LINE-2              PIC X(35).
003700         10  ADDRESS-LINE-3              PIC X(35).
003800         10  ADDRESS-LINE-4              PIC X(35).
003900         10  ADDRESS-LINE-5              PIC X(35).
003901         10  CITY-STATE REDEFINES ADDRESS-LINE-5.
003902             15  CITY-CODE               PIC X(30).
004000             15  STATE-CODE              PIC X(3).
004001             15  FILLER                  PIC X(2).
004100         10  ZIP-POSTAL-CODE             PIC X(15).
004200         10  ZIP-CODE-PREFIX-SUFFIX      REDEFINES
004300                            ZIP-POSTAL-CODE.
004400             15  ZIP-PREFIX              PIC X(5).
004500             15  ZIP-SUFFIX              PIC X(4).
004501             15  FILLER                  PIC X(6).
004600         10  COUNTRY-CODE                PIC XX.
006000     05  USER-AREA-1                     PIC X(60).
006100     05  USER-AREA-2                     PIC X(60).
006200     05  LAST-CHANGE-DATE.
006300         10  LAST-CHANGE-YYYY            PIC 9(4).
006400         10  LAST-CHANGE-MM              PIC 99.
006500         10  LAST-CHANGE-DD              PIC 99.
006510     05  LAST-CHANGE-DATE-R              REDEFINES
006520         LAST-CHANGE-DATE                PIC 9(8).
006600     05  APR-COUNTER                     PIC S9(7) COMP-3.
006700     05  DART-TRANSLATE                  PIC X(05).
006800     05  DART-EFFECTIVE-DATE.
006900         10  DART-EFF-YYYY               PIC 9(04).
007000         10  DART-EFF-MM                 PIC 9(02).
007100         10  DART-EFF-DD                 PIC 9(02).
007200     05  DART-EFFECTIVE-DATE-R           REDEFINES
007300         DART-EFFECTIVE-DATE             PIC 9(8).
007400     05  DART-TERMIN-DATE.
007500         10  DART-TERM-YYYY              PIC 9(04).
007600         10  DART-TERM-MM                PIC 9(02).
007700         10  DART-TERM-DD                PIC 9(02).
007800     05  DART-TERMIN-DATE-R              REDEFINES
007900         DART-TERMIN-DATE                PIC 9(8).
008000     05  ADDRESS-COUNTER                 PIC S9(2).
008000     05  FILLER                          PIC X(10).               ENH1.5
           05  TIME-STAMP                      PIC X(26).               ENH1.5
TB5487     05  ENROLLMENT-PLATFORM             PIC X(2).                        
TB5487         88 E123-AND-IPIPELINE           VALUE 'IE'.                      
TB5487         88 E123                         VALUE 'E '.                      
TB5487         88 IPIPELINE                    VALUE 'I '.                      
TB5487         88 NONE                         VALUE 'N '.            
