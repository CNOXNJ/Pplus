000100*& DOS 01
000200*01  AGENT-CHANGE-TRX.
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
001300     05  COMMON-DATA-AREA.
001400         10  RDW-LENGTH                        PIC S9(04) COMP.
001500         10  FILLER                            PIC  X(02).
001600         10  TRX-COMMON-AREA-KEY.
001700             15  COMPANY-CODE                  PIC  X(03).
001800             15  POLICY-NUMBER                 PIC  X(15).
002200             15  AGENT-ID                      PIC  X(10).
002300             15  AGENT-PROFILE                 PIC  X(03).
002400             15  TRX-CODE                      PIC  X(04).
002500                 88  POL-AGENT-CHG-TRX               VALUE 'CPH '.
002600             15  EFFECTIVE-DATE.
002700                 20  EFFECTIVE-YYYY            PIC  9(04).
002800                 20  EFFECTIVE-MM              PIC  9(02).
002900                 20  EFFECTIVE-DD              PIC  9(02).
003000             15  ONLINE-DATE-TIME-STAMP.
003100                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
003200                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
003300             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
003400                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
003401                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
003402                 88  POLICY-LEVEL              VALUE 'P'.
003403             15  FILLER                        PIC  X(10).
003404         10  HEADER-INFO.
003500             15  ORIGINATOR-INFO.
003600                 20  OPER-ID                   PIC  X(04).
003700                 20  TERM-ID                   PIC  X(04).
003800                 20  ORIGINATOR-CODE           PIC  X(08).
003900             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
004000                 88  DELETED-REVISED-TRX       VALUE 'D' 'R'.
004010                 88  DELETED-TRANSACTION       VALUE 'D'.
004100                 88  REVISED-TRANSACTION       VALUE 'R'.
004200             15  SORT-CLASS-CODE               PIC  9(01).
004300             15  SORT-SEQUENCE                 PIC  9(03).
004400             15  SORT-DATE.
004500                 20  SORT-YYYY                 PIC  9(04).
004600                 20  SORT-MM                   PIC  9(02).
004700                 20  SORT-DD                   PIC  9(02).
004800             15  FILE-CODE-X.
004810                 20  FILE-CODE                 PIC S9(5) COMP-3.
004900             15  PROCESS-DATE.
005000                 20  PROCESS-YYYY              PIC  9(04).
005100                 20  PROCESS-MM                PIC  9(02).
005200                 20  PROCESS-DD                PIC  9(02).
005300             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005400                 88  ONLINE-TRX                VALUE 'OL'.
005410                 88  DSS-GENERATED             VALUE 'DS'.
005700             15  REVERSAL-CODE                 PIC X(01).
005800                 88  REVERSAL-TRX      VALUE 'R'.
005810             15  REVERSAL-DATE.
005820                 20  REVERSAL-YYYY             PIC  9(04).
005830                 20  REVERSAL-MM               PIC  9(02).
005840                 20  REVERSAL-DD               PIC  9(02).
005850             15  REVERSAL-FILE-CODE-X.
005860                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
005900             15  SOURCE-OF-TRX-CODE            PIC  X.
006000                 88  INTERNAL-REVERSAL         VALUE '1'.
006100                 88  EXTERNAL-TRX              VALUE '2'.
006200                 88  INTERNAL-TRX              VALUE '3'.
006300                 88  REAPPLY-TRX               VALUE '4'.
006310             15  TRX-AMOUNT-X.
006311                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
006320             15  ADMIN-SEQUENCE-NO-X.
006321                 20  ADMIN-SEQUENCE-NO        PIC S9(11) COMP-3.
006330             15  COVERAGE-SEQUENCE-NO         PIC XX.
006340             15  EXPLODE-INDICATOR            PIC X.
006350             15  PRODUCT-CODE                 PIC XX.
006360                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
006370                                                  'A4'.
006380                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
006390                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
006400                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
006410                 88  COMMISSION-PRODUCT     VALUE 'C1'.
006420             15  FILLER                        PIC X(5).
006430             15  CLIENT-CONTROL-NUMBER.
006440                 20 SYSTEM-DATE.
006450                    25  SYSTEM-YEAR            PIC 9(2).
006460                    25  SYSTEM-MONTH           PIC 9(2).
006470                    25  SYSTEM-DAY             PIC 9(2).
006480                 20 HOUR-AND-MINUTE            PIC 9(4).
006490                 20 INTERN-EXTERN-IND          PIC X.
006491                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
006492                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
006493                 20 BATCH-CODE                 PIC XX.
006494                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
006495                 20  SEQUENCE-NO                PIC 9(5).
006496             15  CLIENT-ID-NUMBER               PIC X(15).
006497             15  ADMN-POST-NUMBER              PIC X(12).
006498*            15  FILLER                        PIC X(55).          PP0810
006499             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
006500                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
006501                 20 RECORD-TYPE                PIC X(01).          PP0810
006502                 20 ACTION-IND                 PIC X(01).          PP0810
006503                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
006504                 20 PPLUS-FUTURE-USE           PIC X(37).          PP0810
006510             15  ERROR-AREA.
006600                 20  ERROR-CODE                PIC  X(04)
006700                                               OCCURS 10 TIMES.
006800
006900
007000         10  FUND-NUMBER                       PIC X(03).
007100         10  FILLER                            PIC X(38).
007200
007201
007202     05  BROKER-DEALER-INFO.
007203         10  TRADE-PARTNER-ID-NUM              PIC X(20).
007204         10  CLEARINGHOUSE-NAME                PIC X(30).
007205         10  TRADE-PARTNER-CTL-NUM             PIC X(30).
007206         10  CLEARINGHOUSE-CTL-NUM             PIC X(30).
007207         10  DISTRIB-CUST-ACCT-NUM             PIC X(30).
007208         10  DISTRIB-TRX-ID-NUM                PIC X(30).
007209         10  APPLICATION-CTL-NUM               PIC X(20).
007210         10  FILLER-FUTURE-USE                 PIC X(68).
007211     05  TRANSACTION-INFORMATION.
007212         10  TRANS-KEY-AREA.
007213             15  COMM-EXTRACT-KEY.
007214                 20  COMPANY-CODE                PIC X(03).
007215                 20  POLICY-NUMBER               PIC X(15).
007400             15  KEY-FILLER.
007500                 20  PRODUCER-GROUP-CODE         PIC X(02).
007510                     88 PRODUCER-GROUP-01         VALUE '01'.
007520                 20  LEVEL1-AGENT-ROLE-CODE      PIC X(02).
007530                 20  LEVEL1-AGENT-NUMBER.
007540                     25  LEVEL1-AGENT-ID         PIC X(10).
007550                     25  LEVEL1-AGENT-PROFILE    PIC X(03).
007700                 20  TERMINATION-DATE.
007800                     25  TERMINATION-YYYY        PIC 9(04).
007900                     25  TERMINATION-MM          PIC 9(02).
008000                     25  TERMINATION-DD          PIC 9(02).
008100                 20  HIERARCHY-LEVEL             PIC 9(02).
008110                 20  AGENT-NUMBER.
008120                     25  AGENT-ID                PIC X(10).
008130                     25  AGENT-PROFILE           PIC X(03).
008200         10  REST-OF-DATA.
008300             15  REVERSAL-CODE               PIC X(01).
008400                 88  REVERSAL-TRX                VALUE 'R'.
009100             15  OLD-AGENT-NUMBER.
009200                 20  OLD-AGENT-ID            PIC X(10).
009210                     88 NO-OLD-AGENT-NUMBER      VALUE SPACES.
009300                 20  OLD-AGENT-PROFILE       PIC X(03).
009310             15  OLD-AGENT-ROLE-CODE     PIC X(02).
009400             15  OLD-AGENT-HIERARCHY-LEVEL   PIC 9(02).
009410                 88  WRITING-AGENT-CHANGE    VALUE 01.
009500             15  NEW-AGENT-NUMBER.
009600                 20  NEW-AGENT-ID            PIC X(10).
009610                     88 NO-NEW-AGENT-NUMBER      VALUE SPACES.
009700                 20  NEW-AGENT-PROFILE       PIC X(03).
009710             15  NEW-AGENT-ROLE-CODE         PIC X(02).
009800             15  NEW-AGENT-HIERARCHY-LEVEL   PIC 9(02).
010200             15  HIERARCHY-DISPOSITION       PIC X(01).
010300                 88  RETAIN-CURRENT-HIERARCHY         VALUE 'C'.
010400             15  ONLINE-INQUIRY-SUPPORT-AREA.
010500                 20  OLD-AGENT-LAST-NAME     PIC X(05).
010600                 20  NEW-AGENT-LAST-NAME     PIC X(05).
011210             15  EARLIEST-ABC-EFFECTIVE-DATE PIC X(08).
011220                 88  ABC-NOT-PAYABLE            VALUE '99999999'.
011240             15  LAST-FIN-ACTIVITY-DATE      PIC X(08).
011250             15  LAST-NON-FIN-ACTIVITY-DATE  PIC X(08).
011260             15  RECOUPMENT-OCCURRED-IND     PIC X.
011270                 88  RECOUPMENT-OCCURRED              VALUE 'Y'.
011290             15  HIERARCHY-REPLACEMENT-IND   PIC X.
011291                 88  REPLACE-HIERARCHY                VALUE 'Y'.
011292                 88  SAME-HIERARCHY                   VALUE 'S'.
011293             15  COMMISSION-PERCENT-SPLIT-1ST-X.
011294                 20  COMMISSION-PERCENT-SPLIT-1ST PIC S9(03)V9(02)
011295                                                      COMP-3.
011296                 20  COMMISSION-PCT-SPLIT-1ST   REDEFINES
011297                     COMMISSION-PERCENT-SPLIT-1ST PIC S9(01)V9(04)
011298                                                      COMP-3.
011299             15  COMMISSION-PERCENT-SPLIT-RNL-X.
011300                 20  COMMISSION-PERCENT-SPLIT-RNL PIC S9(03)V9(02)
011301                                                      COMP-3.
011302                 20  COMMISSION-PCT-SPLIT-RNL   REDEFINES
011303                     COMMISSION-PERCENT-SPLIT-RNL PIC S9(01)V9(04)
011304                                                      COMP-3.
011305             15  PRODUCTION-PERCENT-SPLIT-1ST-X.
011306                 20  PRODUCTION-PERCENT-SPLIT-1ST PIC S9(03)V9(02)
011307                                                      COMP-3.
011308                 20  PRODUCTION-PCT-SPLIT-1ST   REDEFINES
011309                     PRODUCTION-PERCENT-SPLIT-1ST PIC S9(01)V9(04)
011310                                                      COMP-3.
011311             15  PRODUCTION-PERCENT-SPLIT-RNL-X.
011312                 20  PRODUCTION-PERCENT-SPLIT-RNL PIC S9(03)V9(02)
011313                                                      COMP-3.
011320                 20  PRODUCTION-PCT-SPLIT-RNL   REDEFINES
011330                     PRODUCTION-PERCENT-SPLIT-RNL PIC S9(01)V9(04)
011340                                                      COMP-3.
011500             15  CPM-COUNTER-X.
011501                 20  CPM-COUNTER                  PIC S9(03)
011510                                                      COMP-3.
011520             15  ORIG-COMMISSION-END-DATE         PIC X(08).
011530             15  FILLER                           PIC X(67).
