000100*& DOS 01
000200*01  GS-TRX-REC.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR655  Z000955 11/03    ADDED COVERAGE-CANCEL-TRX(QR)         *
000900* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000910*                      MID-TIER FUNCTIONALITY                    * REL2.4
000911* ESM066 Z001726 2005  COMPLEX CHANGES AND EXPANDED DELETE       * ESM066
000912*                      FUNCTIONALITY                             * ESM066
000913* NBA137 CT07962 12/06 AGENT ADVANCE MODIFICATION                * NBA137
000914* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000915*                      USED AT THE FRONT END                     * PP0810
      * ENH905 CT07962 01/09 LICENSES AND APPOINTMENTS                 * ENH905
F55964* 55964  CNO4ZK  06/22 DSS-F CYCLE CONSOLIDATION                 *  144292
000920*================================================================*
001000     05  RDW-LENGTH                           PIC S9(4) COMP.
001100     05  FILLER                               PIC X(02).
001200     05  TRX-COMMON-AREA-KEY.
001300         10  COMPANY-CODE                     PIC X(3).
001400         10  POLICY-NUMBER                    PIC X(15).
001500         10  AGENT-ID                         PIC X(10).
001600         10  AGENT-PROFILE                    PIC X(3).
001700         10  TRX-CODE                         PIC X(4).
001800             88  COVERAGE-ADD-TRX             VALUE 'GS  ' 'NGS'
F55964                                                    'CVGS'.
001810             88  COVERAGE-ISSUE-TRX           VALUE 'GS  '.
001811             88  COVERAGE-REISSUE-TRX         VALUE 'GR  '.        ESM066
001820             88  COVERAGE-SUBMIT-TRX          VALUE 'NGS '.
001900             88  COVERAGE-DEL-TRX             VALUE 'BR  ' 'NBR'.
001910             88  NEW-BUSINESS-COVER-DEL-TRX   VALUE 'NBR'.
002000             88  COVERAGE-TERMINATION         VALUE 'PB  '.
002010             88  NEW-BUSINESS-COVER-CAN-TRX   VALUE 'NQR'.
002020*******SPR655*****Z000955******11/05/2003*************START*******
002030             88  COVERAGE-CANCEL-TRX          VALUE 'QR  ' 'NQR '.
002040*******SPR655*****Z000955******11/05/2003**************END********
F55964             88  COVERAGE-CONVERSION-TRX      VALUE 'CVGS'.
002100         10  EFFECTIVE-DATE.
002200             15  EFFECTIVE-YYYY               PIC 9(4).
002300             15  EFFECTIVE-MM                 PIC 99.
002400             15  EFFECTIVE-DD                 PIC 99.
002500         10  ONLINE-DATE-TIME-STAMP.
002600             15  DATE-PROCESSED               PIC 9(7) COMP-3.
002700             15  TIME-PROCESSED               PIC 9(7) COMP-3.
002800         10  GROUP-PROCESS-INDICATOR          PIC  X(01).
002810             88  CLIENT-LEVEL                 VALUE 'C' 'G'.
002811             88  GROUP-PLAN-LEVEL             VALUE 'G'.
002820             88  POLICY-LEVEL                 VALUE 'P'.
002830         10  FILLER                           PIC  X(10).
002900     05  HEADER-INFO.
003000         10  ORIGINATOR-INFO.
003100             15  OPER-ID                      PIC X(4).
003200             15  TERM-ID                      PIC X(4).
003300             15  ORIGINATOR-CODE              PIC X(8).
003400         10  ONLINE-DELETED-REVISED-IND       PIC X.
003500             88  DELETED-TRANSACTION              VALUE 'D'.
003600             88  REVISED-TRANSACTION              VALUE 'R'.
003700         10  SORT-CLASS-CODE                  PIC 9.
003800         10  SORT-SEQUENCE                    PIC 9(3).
003900         10  SORT-DATE.
004000             15  SORT-YYYY                    PIC 9(4).
004100             15  SORT-MM                      PIC 99.
004200             15  SORT-DD                      PIC 99.
004300         10  FILE-CODE-X.
004310             15  FILE-CODE                    PIC S9(5) COMP-3.
004400         10  PROCESS-DATE.
004500             15  PROCESS-YYYY                 PIC 9(4).
004600             15  PROCESS-MM                   PIC 99.
004700             15  PROCESS-DD                   PIC 99.
004800         10  SYSTEM-SOURCE-CODE               PIC XX.
004900             88  ONLINE-TRX                       VALUE 'OL'.
005000             88  VANTAGE-ONE                      VALUE 'V1'.
005100             88  UNIVERSAL-LIFE                   VALUE 'UL'.
005200         10  REVERSAL-CODE                    PIC X.
005300             88  REVERSAL-TRX                     VALUE 'R'.
005400         10  REVERSAL-DATE.
005500             15  REVERSAL-YYYY                PIC 9(04).
005600             15  REVERSAL-MM                  PIC 99.
005700             15  REVERSAL-DD                  PIC 99.
005800         10  REVERSAL-FILE-CODE-X.
005810             15  REVERSAL-FILE-CODE           PIC S9(5) COMP-3.
005900         10  SOURCE-OF-TRX-CODE               PIC  X.
006000             88  INTERNAL-REVERSAL                VALUE '1'.
006100             88  EXTERNAL-TRX                     VALUE '2'.
006200             88  INTERNAL-TRX                     VALUE '3'.
006300             88  REAPPLY-TRX                      VALUE '4'.
006400         10  TRX-AMOUNT-X.
006410             15  TRX-AMOUNT                   PIC S9(9)V99 COMP-3.
006500         10  ADMIN-SEQUENCE-NO-X.
006510             15  ADMIN-SEQUENCE-NO            PIC S9(11) COMP-3.
006600         10  COVERAGE-SEQUENCE-NO             PIC XX.
006700         10  EXPLODE-INDICATOR                PIC X.
006800         10  PRODUCT-CODE                     PIC XX.
006810             88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3' 'A4'.
006820             88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
006830             88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
006840             88  UL-PRODUCT             VALUE 'U1' 'U2'.
006841             88  COMMISSION-PRODUCT     VALUE 'C1'.
006850         10  FILLER                           PIC X(5).
006860         10  CLIENT-CONTROL-NUMBER.
006870             15  SYSTEM-DATE.
006880                 20  SYSTEM-YEAR              PIC 9(2).
006890                 20  SYSTEM-MONTH             PIC 9(2).
006891                 20  SYSTEM-DAY               PIC 9(2).
006892             15  HOUR-AND-MINUTE              PIC 9(4).
006893             15  INTERN-EXTERN-IND            PIC X.
006894                 88  EXTERNAL-EXPL-TRX        VALUE 'E'.
006895                 88  INTERNAL-EXPL-TRX        VALUE 'I'.
006896             15  BATCH-CODE                   PIC XX.
006897                 88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
006898             15  SEQUENCE-NO                  PIC 9(5).
006899         10  CLIENT-ID-NUMBER                 PIC X(15).
006900         10  ADMN-POST-NUMBER              PIC X(12).
006901*        10  FILLER                        PIC X(55).              PP0810
006902         10  PPLUS-TRX-COMMON-FETCH-DATA.                          PP0810
006903             15 ORIG-EFFECTIVE-DATE        PIC 9(08).              PP0810
006904             15 RECORD-TYPE                PIC X(01).              PP0810
006905             15 ACTION-IND                 PIC X(01).              PP0810
006906             15 HISTORY-PROCESS-DATE       PIC 9(08).              PP0810
006907             15 PPLUS-FUTURE-USE           PIC X(37).              PP0810
006910         10  ERROR-AREA.
007000             15  ERROR-CODE OCCURS 10         PIC X(4).
007010
007011         10  FUND-NUMBER                      PIC X(03).
007012         10  FILLER                           PIC X(38).
007020     05  BROKER-DEALER-INFO.
007030         10  TRADE-PARTNER-ID-NUM             PIC X(20).
007040         10  CLEARINGHOUSE-NAME               PIC X(30).
007050         10  TRADE-PARTNER-CTL-NUM            PIC X(30).
007060         10  CLEARINGHOUSE-CTL-NUM            PIC X(30).
007070         10  DISTRIB-CUST-ACCT-NUM            PIC X(30).
007080         10  DISTRIB-TRX-ID-NUM               PIC X(30).
007090         10  APPLICATION-CTL-NUM              PIC X(20).
007091         10  FILLER-FUTURE-USE                PIC X(68).
007100     05  TRANSACTION-INFORMATION.
007110         10  POLICY-ADMIN-INFO.
007120             15  INSURED-LAST-NAME           PIC X(35).
007130             15  POLICY-STATUS               PIC X.
007140             15  COVERAGE-QUALIFIER          PIC X(40).
007141             15  COVERAGE-QUALIFIER-R REDEFINES                    NBA137
007142                 COVERAGE-QUALIFIER.                               NBA137
007143                 20  FILLER                  PIC X(39).            NBA137
007144                 20  CQ-FORMAT-METHOD        PIC X(01).            NBA137
007150*            15  FILLER                      PIC X(100).           ESM066
007200             15  OLD-COVERAGE-QUALIFIER      PIC X(40).            ESM066
007201             15  OLD-COVERAGE-QUALIFIER-R REDEFINES                NBA137
007202                 OLD-COVERAGE-QUALIFIER.                           NBA137
007203                 20  FILLER                  PIC X(39).            NBA137
007204                 20  OLD-CQ-FORMT-METHOD     PIC X(01).            NBA137
007210*            15  FILLER                      PIC X(60).            ESM066
007220             15  OLD-CVG-TYPE                PIC X(02).            NBA137
007230             15  OLD-CVG-EFF-DTE             PIC X(08).            NBA137
007240             15  OLD-CVG-APP-SIGN-DTE        PIC X(08).            NBA137
007250             15  OLD-CVG-PLAN-CODE           PIC X(06).            NBA137
007260             15  FILLER                      PIC X(36).            NBA137
007300         10  COVERAGE-TYPE                    PIC XX.
007400             88  TERM-COVERAGE                VALUE 'ID'.
007500             88  ADDITIONAL-INSURED-COVERAGE  VALUE 'GB'.
007600             88  PREMIUM-WAIVER-COVERAGE      VALUE 'GF'.
007700             88  ADB-COVERAGE                 VALUE 'GG'.
007800             88  GPO-COVERAGE                 VALUE 'GI'.
007900             88  COLA-COVERAGE                VALUE 'GN'.
008000             88  FAMILY-COVERAGE              VALUE 'GR'.
008100             88  CHILD-COVERAGE               VALUE 'GR'.
008200         10  MODAL-PREMIUM-X.
008210             15  MODAL-PREMIUM                PIC S9(9)V99 COMP-3.
008300         10  COVERAGE-FACE-X.
008310             15  COVERAGE-FACE                PIC S9(9)V99 COMP-3.
008400         10  ISSUE-AGE-X.
008410             15  ISSUE-AGE                    PIC S9(3)    COMP-3.
008500         10  ADVANCE-INDICATOR                PIC X.
008600             88  COVERAGE-IS-ADVANCEABLE      VALUE 'Y'.
008700         10  SPECIAL-CASE-INDICATOR           PIC X.
008800             88  SPECIAL-CASE-SITUATION       VALUE 'Y'.
008900         10  ISSUE-DATE.
009000             15  ISSUE-YYYY                   PIC 9(4).
009100             15  ISSUE-MM                     PIC 99.
009200             15  ISSUE-DD                     PIC 99.
009300         10  COVERAGE-PLAN-CODE               PIC X(6).
009400         10  SPECIAL-CLASS-CODE               PIC XX.
009500         10  PREMIUM-CLASS-CODE               PIC X.
009600         10  PRODUCER-GROUP-CODE              PIC XX.
009700         10  PRODUCER-INFO OCCURS 10 TIMES.
009800             15  LEVEL1-AGENT-NUMBER.
009900                 20  LEVEL1-AGENT-ID          PIC X(10).
010000                 20  LEVEL1-AGENT-PROFILE     PIC X(3).
010100             15  COMMISSION-PERCENT-1ST-X.
010101                 20  COMMISSION-PERCENT-1ST   PIC S9(3)V99 COMP-3.
010110             15  COMMISSION-PERCENT-RNL-X.
010120                 20  COMMISSION-PERCENT-RNL   PIC S9(3)V99 COMP-3.
010200             15  PRODUCTION-PERCENT-1ST-X.
010201                 20  PRODUCTION-PERCENT-1ST   PIC S9(3)V99 COMP-3.
010210             15  PRODUCTION-PERCENT-RNL-X.
010220                 20  PRODUCTION-PERCENT-RNL   PIC S9(3)V99 COMP-3.
010300         10  APPLICATION-SIGNED-DATE.
010400             15  APPLICATION-SIGNED-YYYY      PIC 9(4).
010500             15  APPLICATION-SIGNED-MM        PIC 99.
010600             15  APPLICATION-SIGNED-DD        PIC 99.
010700         10  TOTAL-ADVANCES-X.
010710             15  TOTAL-ADVANCES               PIC S9(9)V99 COMP-3.
010800         10  TOTAL-RECOUPMENTS-X.
010801             15  TOTAL-RECOUPMENTS            PIC S9(9)V99 COMP-3.
010810         10  NON-STANDARD-IND                 PIC X.
010820         10  NON-STANDARD-PREMIUM-X.
010821             15  NON-STANDARD-PREMIUM         PIC S9(9)V99 COMP-3.
010830         10  SPECIAL-CLASS-COMMISSION-CODE    PIC X.
010840         10  SPECIAL-CLASS-PREMIUM-X.
010841             15  SPECIAL-CLASS-PREMIUM        PIC S9(9)V99 COMP-3.
010850         10  RATING-FACTOR-COMMISSION-CODE    PIC X.
010860         10  RATING-FACTOR-PREMIUM-X.
010861             15  RATING-FACTOR-PREMIUM        PIC S9(9)V99 COMP-3.
010870         10  FLAT-EXTRA-COMMISSION-CODE       PIC X OCCURS 6.
010880         10  FLAT-EXTRA-PREMIUM-X.
010881             15  FLAT-EXTRA-PREMIUM           PIC S9(9)V99 COMP-3.
010890         10  UNDERWRITING-STATUS-CODE         PIC XX.
010891         10  AGENT-CONFLICT-OVERRIDE-IND      PIC X.
010892             88  OVERRIDE-CONFLICT-ERROR      VALUE 'O'.
010900         10  COMMISSION-OPTION-CODE           PIC X(04).
010910         10  INSURED-DOB.
010920             15  INSURED-YYYY                 PIC X(04).
010930             15  INSURED-MM                   PIC X(02).
010940             15  INSURED-DD                   PIC X(02).
010950         10  INSURED-DOB-R REDEFINES
010960             INSURED-DOB                      PIC 9(08).
010970         10  SIGNING-AGENT                    PIC X(10).
010980         10  PLAN-ID                          PIC X(15).
010990*        10  FILLER                           PIC X(21).           ENH905
               10  COV-HO-RECVD-DATE.                                    ENH905
                   15  COV-HO-RECVD-YYYY            PIC X(04).           ENH905
                   15  COV-HO-RECVD-MM              PIC X(02).           ENH905
                   15  COV-HO-RECVD-DD              PIC X(02).           ENH905
               10  COV-HO-RECVD-DATE-R REDEFINES                         ENH905
                   COV-HO-RECVD-DATE                PIC 9(08).           ENH905
               10  COV-ISSUE-STATE                  PIC X(03).           ENH905
               10  COV-RESIDENT-STATE               PIC X(03).           ENH905
               10  COV-APPLN-STATE                  PIC X(03).           ENH905
               10  COV-DELIVERY-STATE               PIC X(03).           ENH905
               10  COV-ISSUE-COUNTY                 PIC X(06).           ENH905
011000         10  USER-AREA1                       PIC X(60).
011100         10  USER-AREA2                       PIC X(60).
F55964         10  B4-CODE                          PIC X(4).
F55964         10  FY-COMM-FACTOR                   PIC S9V9(4) COMP-3.
F55964         10  RN-COMM-FACTOR                   PIC S9V9(4) COMP-3.
F55964         10  THIRD-PARTY-AGENT                PIC X(10).
F55964         10  THIRD-PARTY-PROFILE              PIC X(03).
