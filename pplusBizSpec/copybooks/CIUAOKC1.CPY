000100*& DOS 01
000200*01  KEYCHANGE-TRX-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910* ENH737 Z000955 12/11 DISTRIBUTION TABLES, ADDITIONAL ACCOUNTS  * ENH737
000920*                      AND ACCOUNT POSTING PROCESS.              * ENH737
000930* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000940*                      USED AT THE FRONT END                     * PP0810
001000*================================================================*
001300     05  COMMON-DATA-AREA.
001400         10  RDW-LENGTH                        PIC S9(04) COMP.
001500         10  FILLER                            PIC  X(02).
001600         10  TRX-COMMON-AREA-KEY.
001700             15  COMPANY-CODE                  PIC  X(03).
001800             15  POLICY-NUMBER                 PIC  X(15).
001900             15  AGENT-ID                      PIC  X(10).
002000             15  AGENCY-FIELD   REDEFINES AGENT-ID.
002100                 20  FILLER                    PIC X(04).
002101                 20  AGENCY-NUMBER             PIC X(06).
002102             15  AGENT-PROFILE                 PIC  X(03).
002200             15  DIST-TABLE-ID REDEFINES                           ENH737
002300                 AGENT-PROFILE                 PIC X(03).          ENH737
002400             15  TRX-CODE                      PIC  X(04).
003200                 88  KEYCHANGE-TRX      VALUE 'CKCA'  'CKCB'
003201                                              'CKCC'  'CKCD'.
003202                 88  AGENCY-KEYCHANGE          VALUE 'CKCA'.
003203                 88  AGENT-KEYCHANGE           VALUE 'CKCB'.
003204                 88  ACR-KEYCHANGE             VALUE 'CKCC'.
003210                 88  AGENT-TAX-ID-KEYCHANGE    VALUE 'CKCD'.
003220                 88  TERMINATION-DATE-KEYCHANGE VALUE 'CKCT'.      ENH737
003300             15  EFFECTIVE-DATE.
003400                 20  EFFECTIVE-YYYY            PIC  9(04).
003500                 20  EFFECTIVE-MM              PIC  9(02).
003600                 20  EFFECTIVE-DD              PIC  9(02).
003700             15  EFFECTIVE-DATE-R REDEFINES
003800                 EFFECTIVE-DATE                PIC 9(08).
003900             15  ONLINE-DATE-TIME-STAMP.
004000                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
004100                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
004101             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
004102                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
004103                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
004110                 88  POLICY-LEVEL              VALUE 'P'.
004200             15  FILLER                        PIC  X(10).
004300         10  HEADER-INFO.
004400             15  ORIGINATOR-INFO.
004500                 20  OPER-ID                   PIC  X(04).
004600                 20  TERM-ID                   PIC  X(04).
004700                 20  ORIGINATOR-CODE           PIC  X(08).
004800             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
004900                 88  DELETED-TRANSACTION       VALUE 'D'.
005000                 88  REVISED-TRANSACTION       VALUE 'R'.
005100             15  SORT-CLASS-CODE               PIC  9(01).
005200             15  SORT-SEQUENCE                 PIC  9(03).
005300             15  SORT-DATE.
005400                 20  SORT-YYYY                 PIC  9(04).
005500                 20  SORT-MM                   PIC  9(02).
005600                 20  SORT-DD                   PIC  9(02).
005700             15  FILE-CODE-X.
005710                 20  FILE-CODE                 PIC S9(5) COMP-3.
005800             15  PROCESS-DATE.
005900                 20  PROCESS-YYYY              PIC  9(04).
006000                 20  PROCESS-MM                PIC  9(02).
006100                 20  PROCESS-DD                PIC  9(02).
006200             15  SYSTEM-SOURCE-CODE            PIC  X(02).
006300                 88  ONLINE-TRX                VALUE 'OL'.
006400                 88  NEW-BUSINESS              VALUE 'NB'.
006500                 88  VANTAGE-ONE               VALUE 'V1'.
006600                 88  UNIVERSAL-LIFE            VALUE 'UL'.
006700             15  REVERSAL-CODE                 PIC X(01).
006800                 88  REVERSAL-TRX              VALUE 'R'.
006900                 88  REVERSED-TRX              VALUE 'S'.
007000             15  REVERSAL-DATE.
007100                 20  REVERSAL-YYYY             PIC  9(04).
007200                 20  REVERSAL-MM               PIC  9(02).
007300                 20  REVERSAL-DD               PIC  9(02).
007400             15  REVERSAL-FILE-CODE-X.
007410                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
007500             15  SOURCE-OF-TRX-CODE            PIC  X.
007600                 88  INTERNAL-REVERSAL         VALUE '1'.
007700                 88  EXTERNAL-TRX              VALUE '2'.
007800                 88  INTERNAL-TRX              VALUE '3'.
007900                 88  REAPPLY-TRX               VALUE '4'.
008000             15  TRX-AMOUNT-X.
008010                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
008100             15  ADMIN-SEQUENCE-NO-X.
008110                 20  ADMIN-SEQUENCE-NO         PIC S9(11) COMP-3.
008200             15  COVERAGE-SEQUENCE-NO          PIC XX.
008300             15  EXPLODE-INDICATOR             PIC X.
008400             15  PRODUCT-CODE                  PIC XX.
008410                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
008411                                                  'A4'.
008420                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
008430                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
008440                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
008441                 88  COMMISSION-PRODUCT     VALUE 'C1'.
008450             15  FILLER                        PIC X(5).
008451             15  CLIENT-CONTROL-NUMBER.
008452                 20 SYSTEM-DATE.
008453                    25  SYSTEM-YEAR            PIC 9(2).
008454                    25  SYSTEM-MONTH           PIC 9(2).
008455                    25  SYSTEM-DAY             PIC 9(2).
008456                 20 HOUR-AND-MINUTE            PIC 9(4).
008457                 20 INTERN-EXTERN-IND          PIC X.
008458                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
008459                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
008460                 20 BATCH-CODE                 PIC XX.
008461                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
008462                 20  SEQUENCE-NO               PIC 9(5).
008463             15  CLIENT-ID-NUMBER              PIC X(15).
008470             15  ADMN-POST-NUMBER              PIC X(12).
008480*            15  FILLER                        PIC X(55).          PP0810
008490             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
008491                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
008492                 20 RECORD-TYPE                PIC X(01).          PP0810
008493                 20 ACTION-IND                 PIC X(01).          PP0810
008494                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
008495                 20 PPLUS-FUTURE-USE           PIC X(37).          PP0810
008500             15  ERROR-AREA.
008600                 20  ERROR-CODE                PIC  X(04)
008700                                               OCCURS 10 TIMES.
008710
008711
008712         10  FUND-NUMBER                       PIC X(03).
008713         10  FILLER                            PIC X(38).
008714
008715
008720     05  BROKER-DEALER-INFO.
008730         10  TRADE-PARTNER-ID-NUM              PIC X(20).
008740         10  CLEARINGHOUSE-NAME                PIC X(30).
008750         10  TRADE-PARTNER-CTL-NUM             PIC X(30).
008760         10  CLEARINGHOUSE-CTL-NUM             PIC X(30).
008770         10  DISTRIB-CUST-ACCT-NUM             PIC X(30).
008780         10  DISTRIB-TRX-ID-NUM                PIC X(30).
008790         10  APPLICATION-CTL-NUM               PIC X(20).
008791         10  FILLER-FUTURE-USE                 PIC X(68).
008800     05  TRANSACTION-INFORMATION.
008900         10  OLD-AGENCY-NUMBER               PIC X(06).
008901         10  NEW-AGENCY-NUMBER               PIC X(06).
008902         10  OLD-AGENT-NUMBER.
009000             15  OLD-AGENT-ID                PIC X(10).
009001             15  OLD-AGENT-PROFILE           PIC X(03).
009002         10  NEW-AGENT-NUMBER.
009003             15  NEW-AGENT-ID                PIC X(10).
009004             15  NEW-AGENT-PROFILE           PIC X(03).
009100         10  OLD-TAX-ID-NUMBER.
009200             15  OLD-TAX-ID-NUMBER1-9        PIC X(09).
009210             15  OLD-TAX-ID-SUFFIX           PIC X(01).
009220         10  NEW-TAX-ID-NUMBER.
009230             15  NEW-TAX-ID-NUMBER1-9        PIC X(09).
009240             15  NEW-TAX-ID-SUFFIX           PIC X(01).
009250         10  OLD-TERMINATION-DATE            PIC X(08).            ENH737
009260         10  NEW-TERMINATION-DATE            PIC X(08).            ENH737
009270         10  FILLER                          PIC X(44).            ENH737
009300*        10  FILLER                          PIC X(60).            ENH737
