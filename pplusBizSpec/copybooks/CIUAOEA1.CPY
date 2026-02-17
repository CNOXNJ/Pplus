000100*& DOS 01
000200*01  EA-TRX-REC.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ENH670 CT04962 2/07  AUTO ASSIGN PRODUCER PROFILE              *
000900* ENH669 CT04962 2/07  ADD TEMPLATE FUNCTIONALITY; PAY FREQUENCY *
001000* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
001100*                      MID-TIER FUNCTIONALITY                    * REL2.4
001110* ESM062 Z000955 11/04 COMMISSION VARIABLES ENHANCEMENT          *
001120* NBA137 CT07962 12/06 AGENT ADVANCE MODIFICATION                * NBA137
001130* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
001140*                      USED AT THE FRONT END                     * PP0810
      * ENH905 CT07962 01/09 LICENSES AND APPOINTMENTS                 * ENH905
      * MOD075 ZC00474 11/04 ADD CONSECO PRODUCT CODES                 *MOD075
      * 78593     02/28/2008    SHK    ADD ADMIN-COMPANY-CODE         *    78593
      * 80431     07/17/2008    SHK    ADD BUSINESS DISTRIBUTION CODE *    80431
F55964* 55964  CNO4ZK  06/22 DSS-F CYCLE CONSOLIDATION                 *  144292
001200*================================================================*
001300     05  COMMON-DATA-AREA.
001400         10  RDW-LENGTH                          PIC S9(04) COMP.
001500         10  FILLER                               PIC  X(02).
001600         10  TRX-COMMON-AREA-KEY.
001700             15  COMPANY-CODE                     PIC  X(03).
001800             15  POLICY-NUMBER                    PIC  X(15).
002200             15  AGENT-ID                         PIC  X(10).
002300             15  AGENT-PROFILE                    PIC  X(03).
002400             15  TRX-CODE                         PIC  X(04).
002500                 88  POLICY-ADD-TRX                VALUE 'EA  '
002510                                                         'RPEA'
F55964                                                         'NBEA'
F55964                                                         'NCEA'
F55964                                                         'CVEA'
002600                                                         'NEA '.
002700                 88  POLICY-SUBMIT-TRX             VALUE 'NEA '
F55964                                                         'NBEA'
F55964                                                         'NCEA'.
002801                 88  POLICY-ISSUE-TRX              VALUE 'EA  '
F55964                                                         'CVEA'
002802                                                         'RPEA'.
002810                 88  POLICY-REISSUE-TRX            VALUE 'ER  '.
F55964                 88  POLICY-CONVERSION-TRX         VALUE 'CVEA'.
002900             15  EFFECTIVE-DATE.
003000                 20  EFFECTIVE-YYYY               PIC  9(04).
003100                 20  EFFECTIVE-MM                 PIC  9(02).
003200                 20  EFFECTIVE-DD                 PIC  9(02).
003300             15  ONLINE-DATE-TIME-STAMP.
003400                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
003500                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
003600             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
003610                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
003611                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
003620                 88  POLICY-LEVEL              VALUE 'P'.
003630             15  FILLER                        PIC  X(10).
003700         10  HEADER-INFO.
003800             15  ORIGINATOR-INFO.
003900                 20  OPER-ID                      PIC  X(04).
004000                 20  TERM-ID                      PIC  X(04).
004100                 20  ORIGINATOR-CODE              PIC  X(08).
004200             15  ONLINE-DELETED-REVISED-IND       PIC  X(01).
004300                 88  DELETED-TRANSACTION           VALUE 'D'.
004400                 88  REVISED-TRANSACTION           VALUE 'R'.
004500             15  SORT-CLASS-CODE                  PIC  9(01).
004600             15  SORT-SEQUENCE                    PIC  9(03).
004700             15  SORT-DATE.
004800                 20  SORT-YYYY                    PIC  9(04).
004900                 20  SORT-MM                      PIC  9(02).
005000                 20  SORT-DD                      PIC  9(02).
005100             15  FILE-CODE-X.
005110                 20  FILE-CODE                   PIC S9(5) COMP-3.
005200             15  PROCESS-DATE.
005300                 20  PROCESS-YYYY                 PIC  9(04).
005400                 20  PROCESS-MM                   PIC  9(02).
005500                 20  PROCESS-DD                   PIC  9(02).
005600             15  SYSTEM-SOURCE-CODE               PIC  X(02).
005700                 88  ONLINE-TRX                    VALUE 'OL'.
005800                 88  VANTAGE-ONE                   VALUE 'V1'.
005900                 88  UNIVERSAL-LIFE                VALUE 'UL'.
006000             15  REVERSAL-CODE                    PIC X(01).
006100                 88  REVERSAL-TRX                  VALUE 'R'.
006110             15  REVERSAL-DATE.
006120                 20  REVERSAL-YYYY                PIC  9(04).
006130                 20  REVERSAL-MM                  PIC  9(02).
006140                 20  REVERSAL-DD                  PIC  9(02).
006150             15  REVERSAL-FILE-CODE-X.
006160                 20  REVERSAL-FILE-CODE COMP-3    PIC S9(5).
006200             15  SOURCE-OF-TRX-CODE               PIC  X.
006300                 88  INTERNAL-REVERSAL             VALUE '1'.
006400                 88  EXTERNAL-TRX                  VALUE '2'.
006500                 88  INTERNAL-TRX                  VALUE '3'.
006600                 88  REAPPLY-TRX                   VALUE '4'.
006610             15  TRX-AMOUNT-X.
006611                 20  TRX-AMOUNT         COMP-3    PIC S9(9)V99.
006620             15  ADMIN-SEQUENCE-NO-X.
006621                 20  ADMIN-SEQUENCE-NO  COMP-3    PIC S9(11).
006630             15  COVERAGE-SEQUENCE-NO             PIC XX.
006640             15  EXPLODE-INDICATOR                PIC X.
006650             15  PRODUCT-CODE                     PIC XX.
006660                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
006661                                                  'A4'.
006670                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
006680                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
006690                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
006691                 88  COMMISSION-PRODUCT     VALUE 'C1'.
006700             15  FILLER                           PIC X(5).
006710             15  CLIENT-CONTROL-NUMBER.
006720                 20 SYSTEM-DATE.
006730                    25  SYSTEM-YEAR            PIC 9(2).
006740                    25  SYSTEM-MONTH           PIC 9(2).
006750                    25  SYSTEM-DAY             PIC 9(2).
006760                 20 HOUR-AND-MINUTE            PIC 9(4).
006770                 20 INTERN-EXTERN-IND          PIC X.
006780                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
006790                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
006791                 20 BATCH-CODE                 PIC XX.
006792                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
006793                 20  SEQUENCE-NO                PIC 9(5).
006794             15  CLIENT-ID-NUMBER               PIC X(15).
006800             15  ADMN-POST-NUMBER          PIC X(12).
015400*            15  FILLER                    PIC X(55).              PP0810
015401             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
015402                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
015403                 20 RECORD-TYPE                PIC X(01).          PP0810
015404                 20 ACTION-IND                 PIC X(01).          PP0810
015405                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
015406                 20 PPLUS-FUTURE-USE           PIC X(37).          PP0810
015410             15  ERROR-AREA.
015420                 20  ERROR-CODE                   PIC X(04)
015430                                                 OCCURS 10 TIMES.
015440
015450
015460         10  FUND-NUMBER                   PIC X(03).
015470         10  FILLER                        PIC X(38).
015480
015490
015491     05  BROKER-DEALER-INFO.
015492         10  TRADE-PARTNER-ID-NUM          PIC X(20).
015493         10  CLEARINGHOUSE-NAME            PIC X(30).
015494         10  TRADE-PARTNER-CTL-NUM         PIC X(30).
015495         10  CLEARINGHOUSE-CTL-NUM         PIC X(30).
015496         10  DISTRIB-CUST-ACCT-NUM         PIC X(30).
015497         10  DISTRIB-TRX-ID-NUM            PIC X(30).
015498         10  APPLICATION-CTL-NUM           PIC X(20).
015499         10  FILLER-FUTURE-USE             PIC X(68).
015500     05  TRANSACTION-INFORMATION.
015501         10  INSURED-LAST-NAME             PIC X(35).
015502         10  ANTICIPATED-ANNUAL-PREM-X.
015503             15  ANTICIPATED-ANNUAL-PREM   PIC S9(09)V99 COMP-3.
015504         10  MODAL-PREMIUM-X.
015505             15  MODAL-PREMIUM             PIC S9(09)V99 COMP-3.
015506         10  COVERAGE-FACE-AMOUNT-X.
015507             15  COVERAGE-FACE-AMOUNT      PIC S9(09)V99 COMP-3.
015508         10  ISSUE-STATE                   PIC X(03).
015509         10  ISSUE-DATE.
015510             15  ISSUE-YYYY                PIC 9(04).
015511             15  ISSUE-MM                  PIC 9(02).
015512             15  ISSUE-DD                  PIC 9(02).
015513         10  POLICY-STATUS                 PIC X.
015514         10  STATUTORY-COMPANY-CODE        PIC X(03).
015515         10  PRODUCT-CODE                  PIC X(02).
015516         10  COMMISSION-INDICATOR          PIC X.
015517             88  COMMISSION-NOT-ALLOWED    VALUE 'N'.
015518         10  ADVANCE-INDICATOR             PIC X.
015519             88  TRANSACTION-IS-ADVANCEABLE VALUE 'Y'.
015520         10  BILLING-INFORMATION.
015521             15  BILLING-CLIENT-NUMBER     PIC X(15).
015522             15  BILLING-FREQUENCY         PIC X(02).
015523             15  BILL-OPTION-CODE          PIC X.
015524*****   BILLING SKIP INFORMATION FOR FUTURE USE  *********
015525         10  BILLING-SKIP-INFORMATION  OCCURS 2 TIMES.
015526             15  BEGIN-SKIP-DATE           PIC 9(04).
015527             15  NUMBER-OF-SKIPS           PIC 9(02).
015528             15  RESTART-BILLING-DATE      PIC 9(04).
015529         10  USER-AREA1                    PIC X(60).
015530         10  USER-AREA2                    PIC X(60).
015531         10  ISSUE-AGE-X.
015532             15  ISSUE-AGE                 PIC 9(03) COMP-3.
015533         10  COVERAGE-PLAN-CODE            PIC X(06).
015534         10  PRODUCER-INFO OCCURS 10 TIMES.
015535             20  LEVEL1-AGENT-NUMBER.
015536                 25  LEVEL1-AGENT-ID       PIC X(10).
015537                 25  LEVEL1-AGENT-PROFILE  PIC X(03).
015538             20  COMMISSION-PERCENT-1ST-X.
015539                 25  COMMISSION-PERCENT-1ST
015540                                           PIC S9(3)V99 COMP-3.
015541             20  COMMISSION-PERCENT-RNL-X.
015542                 25  COMMISSION-PERCENT-RNL
015543                                           PIC S9(3)V99 COMP-3.
015544             20  PRODUCTION-PERCENT-1ST-X.
015545                 25  PRODUCTION-PERCENT-1ST
015546                                           PIC S9(3)V99 COMP-3.
015547             20  PRODUCTION-PERCENT-RNL-X.
015548                 25  PRODUCTION-PERCENT-RNL
015549                                           PIC S9(3)V99 COMP-3.
015550             20  SALES-GROUP               PIC X(03).
015551         10  LINE-OF-BUSINESS-CODE         PIC X(03).
015552         10  SERVICING-AGENCY-CODE         PIC X(06).
015553         10  SERVICING-AGENT-NUMBER.
015554             20  SERVICING-AGENT           PIC X(10).
015555             20  SERVICING-AGENT-PROFILE   PIC X(03).
015556         10  APPLICATION-SIGNED-DATE.
015557             20  APPLICATION-SIGNED-YYYY   PIC 9(04).
015558             20  APPLICATION-SIGNED-MM     PIC 9(02).
015559             20  APPLICATION-SIGNED-DD     PIC 9(02).
015560         10  TOTAL-POLICY-ADVANCES-X.
015561             15  TOTAL-POLICY-ADVANCES     PIC S9(9)V99 COMP-3.
015562         10  TOTAL-POLICY-RECOUPMENTS-X.
015563             15  TOTAL-POLICY-RECOUPMENTS  PIC S9(9)V99 COMP-3.
015564         10  MARKET-GROUP-CODE             PIC X(4).
015565         10  COMMISSION-METHOD             PIC X.
015566             88  METHOD-C                      VALUE 'C'.
015567             88  METHOD-E                      VALUE 'E'.
015568             88  METHOD-F                      VALUE 'F'.
015569         10  SPECIAL-CASE-INDICATOR        PIC X.
015570             88  SPECIAL-CASE-SITUATION    VALUE 'Y'.
015571         10  PARTICIPATION-CODE            PIC X.
015572         10  PENSION-CODE                  PIC X.
015573         10  QUALIFICATION-CODE            PIC X.
015574         10  GROUP-INDIVIDUAL-CODE         PIC X.
015575         10  TARGET-INDICATOR              PIC X.
015576             88  TARGET-POLICY             VALUE 'T'.
015577         10  INSURED-SEX                   PIC X.
015578         10  NUMBER-OF-LIVES               PIC S9(7) COMP-3.       ESM062
015579*        10  FILLER                        PIC X(11).              ESM062
015580         10  FILLER                        PIC X(07).              ESM062
015581         10  JOINT-IND                     PIC X.
015582             88  JOINT-POLICY              VALUE 'Y'.
015583         10  PREMIUM-CLASS-CODE            PIC X.
015584         10  SPECIAL-CLASS-CODE            PIC XX.
015585         10  REPLACEMENT-TYPE              PIC X.
015586         10  COVERAGE-QUALIFIER            PIC X(40).
015587         10  COVERAGE-QUALIFIER-R REDEFINES                        NBA137
015588             COVERAGE-QUALIFIER.                                   NBA137
015589             15  FILLER                    PIC X(39).              NBA137
015590             15  CQ-FORMAT-METHOD          PIC X(01).              NBA137
015591         10  NON-STANDARD-IND              PIC X.
015592         10  NON-STANDARD-PREMIUM-X.
015593             15  NON-STANDARD-PREMIUM      PIC S9(9)V99 COMP-3.
015594         10  SPECIAL-CLASS-COMMISSION-CODE PIC X.
015595         10  SPECIAL-CLASS-PREMIUM-X.
015596             15  SPECIAL-CLASS-PREMIUM     PIC S9(9)V99 COMP-3.
015597         10  RATING-FACTOR-COMMISSION-CODE PIC X.
015598         10  RATING-FACTOR-PREMIUM-X.
015599             15  RATING-FACTOR-PREMIUM     PIC S9(9)V99 COMP-3.
015600         10  FLAT-EXTRA-COMMISSION-CODE OCCURS 6 PIC X.
015601         10  FLAT-EXTRA-PREMIUM-X.
015602             15  FLAT-EXTRA-PREMIUM        PIC S9(9)V99 COMP-3.
015603         10  PAID-TO-DATE                  PIC X(8).
015604         10  UNDERWRITING-STATUS-CODE      PIC XX.
015605         10  AGENT-CONFLICT-OVERRIDE-IND   PIC X.
015606             88  OVERRIDE-CONFLICT-ERROR   VALUE 'O'.
015607         10  DELETE-ORIGINATION-CODE       PIC X.
015608             88  NBU-ORIGINATED-DELETE     VALUE 'N'.
015609             88  RPS-ORIGINATED-DELETE     VALUE 'R'.
015610         10  RESIDENT-STATE                PIC X(3).
015611         10  ISSUE-COUNTY                  PIC X(06).
015612         10  ADMIN-POLICY-NUMBER           PIC X(15).
015613         10  PLAN-EFFECTIVE-DATE.
015614             15  PLAN-EFFECTIVE-YYYY       PIC X(04).
015615             15  PLAN-EFFECTIVE-MM         PIC X(02).
015616             15  PLAN-EFFECTIVE-DD         PIC X(02).
015617         10  PLAN-EFFECTIVE-DATE-R REDEFINES
015618             PLAN-EFFECTIVE-DATE           PIC 9(08).
015619         10  UNDERWRITING-ACCEPT-DATE.
015620             15  UNDERWRITING-ACCEPT-YYYY  PIC X(04).
015621             15  UNDERWRITING-ACCEPT-MM    PIC X(02).
015622             15  UNDERWRITING-ACCEPT-DD    PIC X(02).
015623         10  UNDERWRITING-ACCEPT-DATE-R REDEFINES
015624             UNDERWRITING-ACCEPT-DATE      PIC 9(08).
015625         10  PLAN-NAME                     PIC X(80).
015626         10  ADMN-CLASS-CODE               PIC X(02).
015627         10  INSURED-DOB.
015628             15  INSURED-YYYY              PIC X(04).
015629             15  INSURED-MM                PIC X(02).
015630             15  INSURED-DD                PIC X(02).
015631         10  INSURED-DOB-X REDEFINES
015632             INSURED-DOB                   PIC 9(08).
015633         10  SIGNING-AGENT                 PIC X(10).
015640         10  PLAN-ID                       PIC X(15).
015700         10  CONCURRENCY-CODE              PIC X(02).
015800*        10  FILLER                        PIC X(07).             ENH669
      *** SHK *** 02/28/2008 ************************ START ***********    78593
015900*        10  FILLER                        PIC X(03).                78593
               10  ADMIN-COMPANY-CODE            PIC X(03).                78593
      *** SHK *** 02/28/2008 ************************ END   ***********    78593
016000         10  COMM-OPTION-CODE              PIC X(04).             ENH669
016100         10  ORIG-PRODUCER-INFO OCCURS 10 TIMES.                  ENH670
016200             20  ORIG-LEVEL1-NUMBER.                              ENH670
016300                 25  ORIG-LEVEL1-ID        PIC X(10).             ENH670
016400                 25  ORIG-LEVEL1-PROFILE   PIC X(03).             ENH670
      *** SHK *** 07/17/2008 ************************ START ***********    80431
               10  ORIGINAL-BDC                  PIC X(10).                80431
               10  CURRENT-BDC                   PIC X(10).                80431
      *** SHK *** 07/17/2008 ************************ END   ***********    80431
               10  PCR-HO-RECVD-DATE.                                   ENH905
                   15  PCR-HO-RECVD-YYYY         PIC X(04).             ENH905
                   15  PCR-HO-RECVD-MM           PIC X(02).             ENH905
                   15  PCR-HO-RECVD-DD           PIC X(02).             ENH905
               10  PCR-HO-RECVD-DATE-R REDEFINES                        ENH905
                   PCR-HO-RECVD-DATE             PIC 9(08).             ENH905
               10  PCR-APPLN-STATE                PIC X(03).             ENH905
               10  PCR-DELIVERY-STATE            PIC X(03).             ENH905
F55964         10  B4-CODE                       PIC X(4).
F55964         10  FY-COMM-FACTOR                PIC S9V9(4) COMP-3.
F55964         10  RN-COMM-FACTOR                PIC S9V9(4) COMP-3.
F55964         10  THIRD-PARTY-AGENT             PIC X(10).
F55964         10  THIRD-PARTY-PROFILE           PIC X(03).
