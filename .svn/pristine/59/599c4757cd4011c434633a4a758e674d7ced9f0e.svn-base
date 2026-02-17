000100*& DOS 01
000200*01  COST-OF-INSURANCE-TRX-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910* ESM070 Z001726 11/05 COVERAGES VERSUS PHASES                   * ESM070
000920* NBA137 CT07962 12/06 AGENT ADVANCE MODIFICATION                * NBA137
000930* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000940*                      USED AT THE FRONT END                     * PP0810
      * MOD006   WGM  11/04  CONSECO - ADD ORIG-PROCESS-DATE           * MOD006
001000*================================================================*
001300     05  COMMON-DATA-AREA.
001400         10  RDW-LENGTH                        PIC S9(04) COMP.
001500         10  FILLER                            PIC  X(02).
001600         10  TRX-COMMON-AREA-KEY.
001700             15  COMPANY-CODE                  PIC  X(03).
001800             15  POLICY-NUMBER                 PIC  X(15).
001900             15  AGENT-ID                      PIC  X(10).
002000             15  AGENT-PROFILE                 PIC  X(03).
002100             15  TRX-CODE                      PIC  X(04).
002200                 88  COST-OF-INSURANCE-TRX     VALUE 'XA'.
002300             15  EFFECTIVE-DATE.
002400                 20  EFFECTIVE-YYYY            PIC  9(04).
002500                 20  EFFECTIVE-MM              PIC  9(02).
002600                 20  EFFECTIVE-DD              PIC  9(02).
002700             15  EFFECTIVE-DATE-R REDEFINES
002800                 EFFECTIVE-DATE                PIC 9(08).
002900             15  ONLINE-DATE-TIME-STAMP.
003000                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
003100                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
003200             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
003210                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
003211                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
003220                 88  POLICY-LEVEL              VALUE 'P'.
003230             15  FILLER                        PIC  X(10).
003300         10  HEADER-INFO.
003400             15  ORIGINATOR-INFO.
003500                 20  OPER-ID                   PIC  X(04).
003600                 20  TERM-ID                   PIC  X(04).
003700                 20  ORIGINATOR-CODE           PIC  X(08).
003800             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
003900                 88  DELETED-TRANSACTION       VALUE 'D'.
004000                 88  REVISED-TRANSACTION       VALUE 'R'.
004100             15  SORT-CLASS-CODE               PIC  9(01).
004200             15  SORT-SEQUENCE                 PIC  9(03).
004300             15  SORT-DATE.
004400                 20  SORT-YYYY                 PIC  9(04).
004500                 20  SORT-MM                   PIC  9(02).
004600                 20  SORT-DD                   PIC  9(02).
004700             15  FILE-CODE-X.
004710                 20  FILE-CODE                 PIC S9(5) COMP-3.
004800             15  PROCESS-DATE.
004900                 20  PROCESS-YYYY              PIC  9(04).
005000                 20  PROCESS-MM                PIC  9(02).
005100                 20  PROCESS-DD                PIC  9(02).
005200             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005300                 88  ONLINE-TRX                VALUE 'OL'.
005400                 88  VANTAGE-ONE               VALUE 'V1'.
005500                 88  UNIVERSAL-LIFE            VALUE 'UL'.
005600             15  REVERSAL-CODE                 PIC X(01).
005700                 88  REVERSAL-TRX              VALUE 'R'.
005800                 88  REVERSED-TRX              VALUE 'S'.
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
006910                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
007000             15  ADMIN-SEQUENCE-NO-X.
007010                 20  ADMIN-SEQUENCE-NO        PIC S9(11)   COMP-3.
007100             15  COVERAGE-SEQUENCE-NO         PIC XX.
007200             15  EXPLODE-INDICATOR            PIC X.
007300             15  PRODUCT-CODE                 PIC XX.
007310                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
007311                                                  'A4'.
007320                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
007330                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
007340                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
007341                 88  COMMISSION-PRODUCT     VALUE 'C1'.
007350             15  FILLER                       PIC X(5).
007360             15  CLIENT-CONTROL-NUMBER.
007370                 20 SYSTEM-DATE.
007380                    25  SYSTEM-YEAR           PIC 9(2).
007390                    25  SYSTEM-MONTH          PIC 9(2).
007391                    25  SYSTEM-DAY            PIC 9(2).
007392                 20 HOUR-AND-MINUTE           PIC 9(4).
007393                 20 INTERN-EXTERN-IND         PIC X.
007394                    88  EXTERNAL-EXPL-TRX     VALUE 'E'.
007395                    88  INTERNAL-EXPL-TRX     VALUE 'I'.
007396                 20 BATCH-CODE                PIC XX.
007397                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
007398                 20  SEQUENCE-NO              PIC 9(5).
007399             15  CLIENT-ID-NUMBER             PIC X(15).
007400             15  ADMN-POST-NUMBER             PIC X(12).
007401*            15  FILLER                       PIC X(55).           PP0810
007402             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
007403                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
007404                 20 RECORD-TYPE                PIC X(01).          PP0810
007405                 20 ACTION-IND                 PIC X(01).          PP0810
007406                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
      ****** MOD006 ****** 11/05/04 ******* START ****** WMCCABE *******        
007407*                20 PPLUS-FUTURE-USE           PIC X(37).          MOD006 
                       20 ORIG-PROCESS-DATE          PIC 9(08).          MOD006 
                       20 ORIG-PROCESS-DATE-X        REDEFINES           MOD006 
                          ORIG-PROCESS-DATE          PIC X(08).          MOD006 
                       20 PPLUS-FUTURE-USE           PIC X(29).          MOD006 
      ****** MOD006 ****** 11/05/04 *******  END  ****** WMCCABE *******        
007410             15  ERROR-AREA.
007500                 20  ERROR-CODE               PIC  X(04)
007600                                               OCCURS 10 TIMES.
007610         10  FUND-NUMBER                      PIC X(03).
007611         10  FILLER                           PIC X(38).
007620     05  BROKER-DEALER-INFO.
007630         10  TRADE-PARTNER-ID-NUM             PIC X(20).
007640         10  CLEARINGHOUSE-NAME               PIC X(30).
007650         10  TRADE-PARTNER-CTL-NUM            PIC X(30).
007660         10  CLEARINGHOUSE-CTL-NUM            PIC X(30).
007670         10  DISTRIB-CUST-ACCT-NUM            PIC X(30).
007680         10  DISTRIB-TRX-ID-NUM               PIC X(30).
007690         10  APPLICATION-CTL-NUM              PIC X(20).
007691         10  FILLER-FUTURE-USE                PIC X(68).
007700     05  TRANSACTION-INFORMATION.
007800         10  POLICY-ADMIN-INFO.
007900             15  INSURED-LAST-NAME           PIC X(35).
008000             15  POLICY-STATUS               PIC X.
008100             15  COVERAGE-QUALIFIER          PIC X(40).
008110             15  COVERAGE-QUALIFIER-R REDEFINES                    NBA137
008120                 COVERAGE-QUALIFIER.                               NBA137
008130                 20  FILLER                  PIC X(39).            NBA137
008140                 20  CQ-FORMAT-METHOD        PIC X(01).            NBA137
008200*            15  FILLER                      PIC X(100).           NBA137
008210             15  CVG-TYPE                    PIC X(02).            NBA137
008220             15  CVG-EFF-DTE                 PIC X(08).            NBA137
008230             15  CVG-APP-SIGN-DTE            PIC X(08).            NBA137
008240             15  CVG-PLAN-CODE               PIC X(06).            NBA137
008250             15  CVG-PIECE                   PIC X.                NBA137
008260             15  FILLER                      PIC X(75).            NBA137
008300         10  TRX-INPUT-INFO.
008400             15  USER-AREA1                  PIC X(60).
008500             15  USER-AREA2                  PIC X(60).
008510             15  SPECIAL-CLASS-CODE          PIC X(02).
008520             15  PREMIUM-CLASS-CODE          PIC X.
008530             15  COMM-RTE-VAR-CDE-A          PIC X(02).            ESM070
008540             15  COMM-RTE-VAR-CDE-B          PIC X(02).            ESM070
008550             15  COMM-RTE-VAR-CDE-C          PIC X(02).            ESM070
008560             15  FILLER                      PIC X(91).            ESM070
008600*            15  FILLER                      PIC X(97).            ESM070
008700         10  TRX-OUTPUT-INFO.
008800             15  TOTAL-POLICY-COMMISSIONS-X.
008810                 20  TOTAL-POLICY-COMMISSIONS
008820                                             PIC S9(9)V99 COMP-3.
008900             15  LAST-FIN-ACTIVITY-DATE.
009000                 20  LAST-FIN-ACTIVITY-YYYY  PIC X(04).
009100                 20  LAST-FIN-ACTIVITY-MM    PIC X(02).
009200                 20  LAST-FIN-ACTIVITY-DD    PIC X(02).
009300             15  FILLER                      PIC X(27).
