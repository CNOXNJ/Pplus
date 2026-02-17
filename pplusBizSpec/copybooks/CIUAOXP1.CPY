000100*& DOS 01
000200*01  PAYMENT-TRX-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910* MOD1   KSRINV  03/05 ACMIC MOD1 PREMIUM RATE FACTOR            * MOD1
000920* ESM069 Z001726 11/05 PREMIUM REFUND                            * ESM069
000930* ESM070 Z001726 11/05 COVERAGES VERSUS PHASES                   * ESM070
000940*SPR1174 Z007169 02/06 PASS PREMIUM DURATION TO BW               * SPR1174
000950* NBA137 CT07962 12/06 AGENT ADVANCE MODIFICATION                * NBA137
000960* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000970*                      USED AT THE FRONT END                     * PP0810
      * MOD006   WGM  11/04  CONSECO - ADD ORIG-PROCESS-DATE           * MOD006
F55964* 55964  CNO4ZK  06/22 DSS-F CYCLE CONSOLIDATION                 *  144292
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
F55964                 88  INCLUSIVE-REG-PAYMENT-TRX
F55964                     VALUE 'NA' 'NAO' 'ND' 'RA'.
002400                 88  REG-PAYMENT-TRX
002500                     VALUE 'NA' 'ND' 'NF' 'RA' 'NP' 'NAI' 'NV'.
F55964                 88  INCLUSIVE-DUMP-IN-PAYMENT-TRX   VALUE 'MA  '
F55964                                                    'MAO ' 'ME  '.
002800                 88  DUMP-IN-PAYMENT-TRX             VALUE 'MA  '
002900                                                           'ME  '.
003000                 88  PAYMENT-TRX
003010                     VALUE 'NA' 'ND' 'NF' 'RA' 'NP' 'NAI'
003020                           'NV' 'ME' 'MA'.
003200                 88  REINSTATEMENT-TRX               VALUE 'RA  '.
003300             15  EFFECTIVE-DATE.
003400                 20  EFFECTIVE-YYYY            PIC  9(04).
003500                 20  EFFECTIVE-MM              PIC  9(02).
003600                 20  EFFECTIVE-DD              PIC  9(02).
003700             15  EFFECTIVE-DATE-R REDEFINES
003800                 EFFECTIVE-DATE                PIC 9(08).
003900             15  ONLINE-DATE-TIME-STAMP.
004000                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
004100                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
004200             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
004210                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
004211                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
004220                 88  POLICY-LEVEL              VALUE 'P'.
004230             15  FILLER                        PIC  X(10).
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
007910                 88  PARTIAL-REVERSAL          VALUE 'P'.
007920             15  TRX-AMOUNT-X.
008000                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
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
008460             15  CLIENT-CONTROL-NUMBER.
008470                 20 SYSTEM-DATE.
008480                    25  SYSTEM-YEAR            PIC 9(2).
008490                    25  SYSTEM-MONTH           PIC 9(2).
008491                    25  SYSTEM-DAY             PIC 9(2).
008492                 20 HOUR-AND-MINUTE            PIC 9(4).
008493                 20 INTERN-EXTERN-IND          PIC X.
008494                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
008495                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
008496                 20 BATCH-CODE                 PIC XX.
008497                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
008498                 20  SEQUENCE-NO               PIC 9(5).
008499             15  CLIENT-ID-NUMBER              PIC X(15).
008500             15  ADMN-POST-NUMBER              PIC X(12).
008501*            15  FILLER                        PIC X(55).          PP0810
008502             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
008503                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
008504                 20 RECORD-TYPE                PIC X(01).          PP0810
008505                 20 ACTION-IND                 PIC X(01).          PP0810
008506                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
      ****** MOD006 ****** 11/05/04 ******* START ****** WMCCABE *******
008507*                20 PPLUS-FUTURE-USE           PIC X(37).          MOD006
                       20 ORIG-PROCESS-DATE          PIC 9(08).          MOD006
                       20 ORIG-PROCESS-DATE-X        REDEFINES           MOD006
                          ORIG-PROCESS-DATE          PIC X(08).          MOD006
                       20 PPLUS-FUTURE-USE           PIC X(29).          MOD006
      ****** MOD006 ****** 11/05/04 *******  END  ****** WMCCABE *******
008510             15  ERROR-AREA.
008600                 20  ERROR-CODE                PIC  X(04)
008700                                               OCCURS 10 TIMES.
008710         10  FUND-NUMBER                       PIC X(03).
008711         10  FILLER                            PIC X(38).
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
008900         10  POLICY-ADMIN-INFO.
009000             15  INSURED-LAST-NAME           PIC X(35).
009100             15  POLICY-STATUS               PIC X.
009200             15  COVERAGE-QUALIFIER          PIC X(40).
009210             15  COVERAGE-QUALIFIER-R REDEFINES                    NBA137
009220                 COVERAGE-QUALIFIER.                               NBA137
009230                 20  FILLER                  PIC X(39).            NBA137
009240                 20  CQ-FORMAT-METHOD        PIC X(01).            NBA137
009300*            15  FILLER                      PIC X(100).           NBA137
009310             15  CVG-TYPE                    PIC X(02).            NBA137
009320             15  CVG-EFF-DTE                 PIC X(08).            NBA137
009330             15  CVG-APP-SIGN-DTE            PIC X(08).            NBA137
009340             15  CVG-PLAN-CODE               PIC X(06).            NBA137
009350             15  CVG-PIECE                   PIC X.                NBA137
009360             15  FILLER                      PIC X(75).            NBA137
009400         10  TRX-INPUT-INFO.
009500             15  PREMIUM-CATEGORY            PIC X.
009600                 88  PREMIUM-CATEGORY-1      VALUE '1'.
009700                 88  PREMIUM-CATEGORY-2      VALUE '2'.
009800                 88  PREMIUM-CATEGORY-3      VALUE '3'.
009900             15  COMMISSION-INDICATOR        PIC X.
010000                 88  COMMISSION-NOT-ALLOWED      VALUE 'N'.
010100             15  MULTIPLE-PYMT-IND           PIC 99.
010200             15  1035-INDICATOR              PIC X.
010300             15  INITIAL-PAYMENT-INDICATOR   PIC X.
010400                 88  INITIAL-PREMIUM-PAYMENT     VALUE 'Y'.
010500             15  PERCENT-OVERRIDE-X.
010501                 20  PERCENT-OVERRIDE        PIC S9(3)V99 COMP-3.
010510                 20  PCT-OVERRIDE REDEFINES PERCENT-OVERRIDE
010520                                             PIC S9V9(4)  COMP-3.
010600             15  DURATION-OVERRIDE-X.
010610                 20  DURATION-OVERRIDE       PIC S9(3)    COMP-3.
010700             15  DURATION-ADJUSTMENT-X.
010710                 20  DURATION-ADJUSTMENT     PIC S9(3)    COMP-3.
010800             15  SURRENDERED-AMOUNT-X.
010810                 20  SURRENDERED-AMOUNT      PIC S9(9)V99 COMP-3.
010900             15  SURRD-BY-FILE-CODE-X.
010910                 20  SURRD-BY-FILE-CODE      PIC S9(5)    COMP-3.
011000             15  USER-AREA1                  PIC X(60).
011100             15  USER-AREA2                  PIC X(60).
011200             15  TRX-DESCRIPTION             PIC X(40).
011300             15  PERCENT-OVERRIDE-INDICATOR  PIC X.
011400                 88  PERCENT-OVERRIDDEN      VALUE 'Y'.
011410             15  SPECIAL-CLASS-CODE          PIC X(02).
011420             15  PREMIUM-CLASS-CODE          PIC X.
011500             15  SEQUENCE-CAP-INDICATOR      PIC X.
011501                 88  SEQUENCE-CAP-CREATED    VALUE 'Y'.
011502                 88  NEW-PROD-GR-BUILT       VALUE 'P'.
011503             15  PLAN-FIRST-DEPOSIT-DATE.
011504                 20 PLAN-FIRST-DEPOSIT-YYYY  PIC X(4).
011505                 20 PLAN-FIRST-DEPOSIT-MM    PIC X(2).
011506                 20 PLAN-FIRST-DEPOSIT-DD    PIC X(2).
011507             15  PREMIUM-RATE-FACTOR         PIC S99V999 COMP-3.  MOD1
011508             15 CONTRA-PREMIUM-IND           PIC X.                ESM069
011509                 88 CONTRA-PREMIUM           VALUE 'Y'.            ESM069
011510             15  COMM-RTE-VAR-CDE-A          PIC X(2).             ESM070
011511             15  COMM-RTE-VAR-CDE-B          PIC X(2).             ESM070
011512             15  COMM-RTE-VAR-CDE-C          PIC X(2).             ESM070
011513*            15  FILLER                      PIC X(47).           MOD1
011514*            15  FILLER                      PIC X(44).            ESM069
011515*            15  FILLER                      PIC X(43).            ESM070
F55964             15  NSF-INDICATOR               PIC X(01).
F55964             15  PLAN-CODE-OVERRIDE          PIC X(06).
F55964             15  PLAN-OVERRIDE-INDICATOR     PIC X(01).
F55964                 88  PLAN-OVERRIDDEN         VALUE 'Y'.
F55964             15  FILLER                      PIC X(29).            ESM070
F55964*            15  FILLER                      PIC X(37).            ESM070
011517             15  NON-STANDARD-INDICATOR      PIC X.
011520             15  SPECIAL-CLASS-COMMISSION-CODE PIC X.
011530             15  SPECIAL-CLASS-COMMISSION-IND  PIC X.
011531                 88  SPECIAL-CLASS-COMMISSIONABLE VALUE 'Y'.
011540             15  SPECIAL-CLASS-PREMIUM-X.
011541                 20  SPECIAL-CLASS-PREMIUM   PIC S9(9)V99 COMP-3.
011550             15  RATING-FACTOR-COMMISSION-CODE PIC X.
011560             15  RATING-FACTOR-COMMISSION-IND  PIC X.
011561                 88  RATING-FACTOR-COMMISSIONABLE VALUE 'Y'.
011570             15  RATING-FACTOR-PREMIUM-X.
011571                 20  RATING-FACTOR-PREMIUM   PIC S9(9)V99 COMP-3.
011580             15  FLAT-EXTRA-INFO OCCURS 6.
011581                 20  FLAT-EXTRA-COMMISSION-CODE  PIC X.
011590                 20  FLAT-EXTRA-COMMISSION-IND   PIC X.
011591                     88  FLAT-EXTRA-COMMISSIONABLE VALUE 'Y'.
011592                 20  FLAT-EXTRA-PREMIUM-X.
011593                     25  FLAT-EXTRA-PREMIUM  PIC S9(9)V99 COMP-3.
011594             15  BASIS-AMOUNT-X.
011595                 20  BASIS-AMOUNT            PIC S9(9)V99 COMP-3.
011596             15  PRIOR-PAID-TO-DATE          PIC X(8).
011597             15  PAID-TO-DATE                PIC X(8).
011600         10  TRX-OUTPUT-INFO.
011700             15  TOTAL-POLICY-COMMISSIONS-X.
011710                 20  TOTAL-POLICY-COMMISSIONS
011720                                             PIC S9(9)V99 COMP-3.
011800             15  LAST-FIN-ACTIVITY-DATE.
011900                 20  LAST-FIN-ACTIVITY-YYYY  PIC X(04).
012000                 20  LAST-FIN-ACTIVITY-MM    PIC X(02).
012100                 20  LAST-FIN-ACTIVITY-DD    PIC X(02).
012200             15  PREMIUM-DURATION            PIC X(03).            SPR1174
012210             15  FILLER                      PIC X(202).           SPR1174
012300*****        15  FILLER                      PIC X(205).           SPR1174
