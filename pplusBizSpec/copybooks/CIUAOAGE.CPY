000100*& DOS 01
000200*01  AGENT-HIERARCHY-CHANGE-TRX.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000920*                      USED AT THE FRONT END                     * PP0810
001000*================================================================*
001102     05  COMMON-DATA-AREA.
001103         10  RDW-LENGTH                        PIC S9(04) COMP.
001200         10  FILLER                            PIC  X(02).
001300         10  TRX-COMMON-AREA-KEY.
001400             15  COMPANY-CODE                  PIC  X(03).
001500             15  POLICY-NUMBER                 PIC  X(15).
001600             15  AGENT-ID                      PIC  X(10).
001700             15  AGENT-PROFILE                 PIC  X(03).
001800             15  TRX-CODE                      PIC  X(04).
001900                 88  HIERARCHY-CHANGE-TRX            VALUE 'CHR '.
002000             15  EFFECTIVE-DATE.
002100                 20  EFFECTIVE-YYYY            PIC  9(04).
002200                 20  EFFECTIVE-MM              PIC  9(02).
002300                 20  EFFECTIVE-DD              PIC  9(02).
002400             15  ONLINE-DATE-TIME-STAMP.
002500                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
002600                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
002700         10  GROUP-PROCESS-INDICATOR       PIC  X(01).
002800             88  CLIENT-LEVEL              VALUE 'C' 'G'.
002810             88  GROUP-PLAN-LEVEL          VALUE 'G'.
002900             88  POLICY-LEVEL              VALUE 'P'.
003000         10  FILLER                        PIC  X(10).
003500         10  HEADER-INFO.
003600             15  ORIGINATOR-INFO.
003700                 20  OPER-ID                   PIC  X(04).
003800                 20  TERM-ID                   PIC  X(04).
003900                 20  ORIGINATOR-CODE           PIC  X(08).
004000             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
004100                 88  DELETED-REVISED-TRX       VALUE 'D' 'R'.
004200                 88  DELETED-TRANSACTION       VALUE 'D'.
004300                 88  REVISED-TRANSACTION       VALUE 'R'.
004400             15  SORT-CLASS-CODE               PIC  9(01).
004500             15  SORT-SEQUENCE                 PIC  9(03).
004600             15  SORT-DATE.
004700                 20  SORT-YYYY                 PIC  9(04).
004800                 20  SORT-MM                   PIC  9(02).
004900                 20  SORT-DD                   PIC  9(02).
005000             15  FILE-CODE-X.
005010                 20  FILE-CODE                 PIC S9(5) COMP-3.
005100             15  PROCESS-DATE.
005200                 20  PROCESS-YYYY              PIC  9(04).
005300                 20  PROCESS-MM                PIC  9(02).
005400                 20  PROCESS-DD                PIC  9(02).
005500             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005600                 88  ONLINE-TRX                VALUE 'OL'.
005700             15  REVERSAL-CODE                 PIC X(01).
005800                 88  REVERSAL-TRX      VALUE 'R'.
005900             15  REVERSAL-DATE.
006000                 20  REVERSAL-YYYY             PIC  9(04).
006100                 20  REVERSAL-MM               PIC  9(02).
006200                 20  REVERSAL-DD               PIC  9(02).
006300             15  REVERSAL-FILE-CODE-X.
006310                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
006400             15  SOURCE-OF-TRX-CODE            PIC  X.
006500                 88  INTERNAL-REVERSAL         VALUE '1'.
006600                 88  EXTERNAL-TRX              VALUE '2'.
006700                 88  INTERNAL-TRX              VALUE '3'.
006800                 88  REAPPLY-TRX               VALUE '4'.
006900             15  TRX-AMOUNT-X.
006910                 20  TRX-AMOUNT             PIC S9(9)V99 COMP-3.
007000             15  ADMIN-SEQUENCE-NO-X.
007010                 20  ADMIN-SEQUENCE-NO      PIC S9(11) COMP-3.
007100             15  COVERAGE-SEQUENCE-NO       PIC XX.
007200             15  EXPLODE-INDICATOR          PIC X.
007300             15  PRODUCT-CODE               PIC XX.
007400                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
007500                                                  'A4'.
007600                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
007700                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
007800                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
007900                 88  COMMISSION-PRODUCT     VALUE 'C1'.
008000             15  FILLER                        PIC X(5).
008010         10  CLIENT-CONTROL-NUMBER.
008020             15  SYSTEM-DATE.
008030                 20  SYSTEM-YEAR            PIC 9(2).
008040                 20  SYSTEM-MONTH           PIC 9(2).
008050                 20  SYSTEM-DAY             PIC 9(2).
008060             15  HOUR-AND-MINUTE            PIC 9(4).
008070             15  INTERN-EXTERN-IND          PIC X.
008080                 88  EXTERNAL-EXPL-TRX      VALUE 'E'.
008090                 88  INTERNAL-EXPL-TRX      VALUE 'I'.
008091             15  BATCH-CODE                 PIC XX.
008092                 88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
008093             15  SEQUENCE-NO                PIC 9(5).
008094         10  CLIENT-ID-NUMBER               PIC X(15).
008095         10  ADMN-POST-NUMBER               PIC X(12).
008096*        10  FILLER                         PIC X(55).              PP0810
008097         10  PPLUS-TRX-COMMON-FETCH-DATA.                          PP0810
008098             15 ORIG-EFFECTIVE-DATE         PIC 9(08).             PP0810
008099             15 RECORD-TYPE                 PIC X(01).             PP0810
008100             15 ACTION-IND                  PIC X(01).             PP0810
008101             15 HISTORY-PROCESS-DATE        PIC 9(08).             PP0810
008102             15 PPLUS-FUTURE-USE            PIC X(37).             PP0810
008110         10  ERROR-AREA.
008200             15  ERROR-CODE                PIC  X(04)
008300                                           OCCURS 10 TIMES.
008400
008500
008600         10  FUND-NUMBER                   PIC X(03).
008700         10  FILLER                        PIC X(38).
008800
008801
008802     05  BROKER-DEALER-INFO.
008803         10  TRADE-PARTNER-ID-NUM          PIC X(20).
008804         10  CLEARINGHOUSE-NAME            PIC X(30).
008805         10  TRADE-PARTNER-CTL-NUM         PIC X(30).
008806         10  CLEARINGHOUSE-CTL-NUM         PIC X(30).
008807         10  DISTRIB-CUST-ACCT-NUM         PIC X(30).
008808         10  DISTRIB-TRX-ID-NUM            PIC X(30).
008809         10  APPLICATION-CTL-NUM           PIC X(20).
008810         10  FILLER-FUTURE-USE             PIC X(68).
008811     05  TRANSACTION-INFORMATION.
008812         10  TRANS-KEY-AREA.
008813             15  COMM-EXTRACT-KEY.
008814                 20  COMPANY-CODE                PIC X(03).
008815                 20  POLICY-NUMBER               PIC X(15).
008900             15  KEY-FILLER.
009000                 20  PRODUCER-GROUP-CODE         PIC X(02).
009100                     88 PRODUCER-GROUP-01         VALUE '01'.
009200                 20  LEVEL1-AGENT-ROLE-CODE      PIC X(02).
009300                 20  LEVEL1-AGENT-NUMBER.
009400                     25  LEVEL1-AGENT-ID         PIC X(10).
009401                     25  LEVEL1-AGENT-PROFILE    PIC X(03).
009402                 20  TERMINATION-DATE.
009403                     25  TERMINATION-YYYY        PIC 9(04).
009500                     25  TERMINATION-MM          PIC 9(02).
009600                     25  TERMINATION-DD          PIC 9(02).
009700                 20  HIERARCHY-LEVEL             PIC 9(02).
009800                 20  AGENT-NUMBER.
009900                     25  AGENT-ID                PIC X(10).
010000                     25  AGENT-PROFILE           PIC X(03).
010100         10  REST-OF-DATA.
010200             15  REVERSAL-CODE               PIC X(01).
010300                 88  REVERSAL-TRX                VALUE 'R'.
010400             15  OLD-AGENT-NUMBER.
010500                 20  OLD-AGENT-ID            PIC X(10).
010600                     88 NO-OLD-AGENT-NUMBER      VALUE SPACES.
010700                 20  OLD-AGENT-PROFILE       PIC X(03).
010800             15  OLD-AGENT-HIERARCHY-LEVEL   PIC 9(02).
010900                 88  WRITING-AGENT-CHANGE    VALUE 01.
011000             15  NEW-AGENT-NUMBER.
011100                 20  NEW-AGENT-ID            PIC X(10).
011200                     88 NO-NEW-AGENT-NUMBER      VALUE SPACES.
011300                 20  NEW-AGENT-PROFILE       PIC X(03).
011400             15  NEW-AGENT-HIERARCHY-LEVEL   PIC 9(02).
011700             15  EARLIEST-ABC-EFFECTIVE-DATE PIC X(08).
011800                 88  ABC-NOT-PAYABLE            VALUE '99999999'.
011900             15  LAST-FIN-ACTIVITY-DATE      PIC X(08).
012000             15  LAST-NON-FIN-ACTIVITY-DATE  PIC X(08).
012100             15  RECOUPMENT-OCCURRED-IND     PIC X.
012200                 88  RECOUPMENT-OCCURRED              VALUE 'Y'.
012210             15  ORIG-COMMISSION-END-DATE    PIC X(08).
012300             15  STAT-COMP-CODE              PIC X(3).
012400             15  INS-LAST-NAME               PIC X(35).
012500         10  CNG-TRN-AGENT-DATA-AREA.
012600           12  CNG-TRN-AGENT-OCCURENCE OCCURS 20 TIMES.
012700             15  CNG-TRN-AGENT-ID                 PIC X(10).
012800             15  CNG-TRN-AGENT-PROFILE            PIC X(03).
012810             15  CNG-TRN-AGENT-ROLE-CODE          PIC X(02).
012900             15  CNG-TRN-HIERARCHY-LEVEL          PIC 9(02).
013000             15  CNG-TRN-CONTRACT-TYPE            PIC X(6).
013100             15  CNG-TRN-LICENSE-STATUS           PIC X.
013200                 88  PENDING-STATUS               VALUE 'P'.
013300             15  CNG-TRN-COMM-RATE-OVRIDE-XX.
013310                 20  CNG-TRN-COMM-RATE-OVRIDE  PIC S9(03)V9(06)
013400                                               COMP-3.
013600                 20  CNG-TRN-COMM-RATE-OVRIDE-X REDEFINES
013700                     CNG-TRN-COMM-RATE-OVRIDE     PIC X(5).
013702             15  CNG-TRN-TABLE-ENTRY-OVERRIDE     PIC X(3).
013703             15  CNG-TRN-OVERRIDE-INDICATOR       PIC X.
013704                 88  CHG-TRN-COMM-TBL-ENTRY       VALUE 'T'.
013800         10  CNG-RECOUPMENT-AMOUNT-AREA.
013900             15  RECOUP-DOLLARS          OCCURS 20 TIMES.
014000               20  RECOUP-DOLLAR-AMT-X.
014010                 25  RECOUP-DOLLAR-AMT   PIC S9(09)V99
014100                                           COMP-3.
014200         10  HISTORY-AGENT-DATA-AREA.
014300           12  HISTORY-AGENT-DATA-OCCURENCE OCCURS 20 TIMES.
014400             15  HISTORY-AGENT-ID                 PIC X(10).
014500             15  HISTORY-AGENT-PROFILE            PIC X(03).
014600             15  HISTORY-HIERARCHY-LEVEL          PIC 9(02).
014700             15  HISTORY-CONTRACT-TYPE            PIC X(06).
014800             15  HISTORY-COMM-RATE-OVRIDE-X.
014810                 20  HISTORY-COMM-RATE-OVRIDE  PIC S9(03)V9(06)
014900                                            COMP-3.
015000             15  HISTORY-TABLE-ENTRY-OVERRIDE     PIC X(3).
015100             15  HISTORY-OVERRIDE-INDICATOR       PIC X.
015200                 88  HISTORY-COMM-TBL-ENTRY       VALUE 'T'.
015300         10  PPLUS-CNG-TRAN-OCC-CTR               PIC S9(2).
015400         10  FILLER                               PIC X(37).
