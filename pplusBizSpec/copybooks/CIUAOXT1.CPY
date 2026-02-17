000100*& DOS 01
000200*01  TERMINATION-TRX-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000920*                      USED AT THE FRONT END                     * PP0810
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
002200                 88  DEATH-TRX                       VALUE 'PA  '.
002201                 88  JOINT-DEATH-TRX                 VALUE 'PJ  '.
002210                 88  FULL-ACCELERATION-TRX           VALUE 'PHF '.
002300                 88  CANCELLATION-TRX                VALUE 'QA  '
002310                                                           'NQA '.
002320                 88  NEW-BUSINESS-CANCEL-TRX         VALUE 'NQA '.
002400                 88  FULL-ANNUITIZATION              VALUE 'TZ  '.
002500                 88  PARTIAL-ANNUITIZATION           VALUE 'TY  '.
002600                 88  FULL-SURRENDER-TRX              VALUE 'TA  '.
002700                 88  PARTIAL-SURRENDER-TRX           VALUE 'TB  '.
002800                 88  PAYOUT-TRX                      VALUE 'TK  '.
002900                 88  LAPSE-TRX                       VALUE 'TL  '.
003000                 88  WITHDRAWAL-TRX
003100                      VALUE 'TW' 'TQ'.
003200                 88  PARTIALS
003300                      VALUE 'TB' 'TK' 'TW' 'TQ' 'TY'.
003400                 88  TERMINATION-TRX
003500                      VALUE 'NQA' 'QA' 'PA' 'TA' 'TL' 'TZ' 'PHF'
003510                            'PJ '.
003600             15  EFFECTIVE-DATE.
003700                 20  EFFECTIVE-YYYY            PIC  9(04).
003800                 20  EFFECTIVE-MM              PIC  9(02).
003900                 20  EFFECTIVE-DD              PIC  9(02).
004000             15  EFFECTIVE-DATE-R REDEFINES
004100                 EFFECTIVE-DATE                PIC 9(08).
004200             15  ONLINE-DATE-TIME-STAMP.
004300                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
004400                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
004500             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
004510                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
004511                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
004520                 88  POLICY-LEVEL              VALUE 'P'.
004530             15  FILLER                        PIC  X(10).
004600         10  HEADER-INFO.
004700             15  ORIGINATOR-INFO.
004800                 20  OPER-ID                   PIC  X(04).
004900                 20  TERM-ID                   PIC  X(04).
005000                 20  ORIGINATOR-CODE           PIC  X(08).
005100             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
005200                 88  DELETED-TRANSACTION       VALUE 'D'.
005300                 88  REVISED-TRANSACTION       VALUE 'R'.
005400             15  SORT-CLASS-CODE               PIC  9(01).
005500             15  SORT-SEQUENCE                 PIC  9(03).
005600             15  SORT-DATE.
005700                 20  SORT-YYYY                 PIC  9(04).
005800                 20  SORT-MM                   PIC  9(02).
005900                 20  SORT-DD                   PIC  9(02).
005910             15  SORT-DATE-R                   REDEFINES
005920                 SORT-DATE                     PIC  9(08).
006000             15  FILE-CODE-X.
006010                 20  FILE-CODE                 PIC S9(5) COMP-3.
006100             15  PROCESS-DATE.
006200                 20  PROCESS-YYYY              PIC  9(04).
006300                 20  PROCESS-MM                PIC  9(02).
006400                 20  PROCESS-DD                PIC  9(02).
006410             15  PROCESS-DATE-R                REDEFINES
006420                 PROCESS-DATE                  PIC  9(08).
006500             15  SYSTEM-SOURCE-CODE            PIC  X(02).
006600                 88  ONLINE-TRX                VALUE 'OL'.
006700                 88  NEW-BUSINESS              VALUE 'NB'.
006800                 88  VANTAGE-ONE               VALUE 'V1'.
006900                 88  UNIVERSAL-LIFE            VALUE 'UL'.
007000             15  REVERSAL-CODE                 PIC X(01).
007100                 88  REVERSAL-TRX              VALUE 'R'.
007200                 88  REVERSED-TRX              VALUE 'S'.
007300             15  REVERSAL-DATE.
007400                 20  REVERSAL-YYYY             PIC  9(04).
007500                 20  REVERSAL-MM               PIC  9(02).
007600                 20  REVERSAL-DD               PIC  9(02).
007610             15  REVERSAL-DATE-R               REDEFINES
007620                 REVERSAL-DATE                 PIC  9(08).
007700             15  REVERSAL-FILE-CODE-X.
007710                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
007800             15  SOURCE-OF-TRX-CODE            PIC  X.
007900                 88  INTERNAL-REVERSAL         VALUE '1'.
008000                 88  EXTERNAL-TRX              VALUE '2'.
008100                 88  INTERNAL-TRX              VALUE '3'.
008200                 88  REAPPLY-TRX               VALUE '4'.
008210                 88  PARTIAL-REVERSAL          VALUE 'P'.
008300             15  TRX-AMOUNT-X.
008310                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
008400             15  ADMIN-SEQUENCE-NO-X.
008410                 20  ADMIN-SEQUENCE-NO         PIC S9(11) COMP-3.
008500             15  COVERAGE-SEQUENCE-NO          PIC XX.
008600             15  EXPLODE-INDICATOR             PIC X.
008700             15  PRODUCT-CODE                  PIC XX.
008710                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
008711                                                  'A4'.
008720                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
008730                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
008740                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
008741                 88  COMMISSION-PRODUCT     VALUE 'C1'.
008750             15  FILLER                        PIC X(5).
008760             15  CLIENT-CONTROL-NUMBER.
008770                 20 SYSTEM-DATE.
008780                    25  SYSTEM-YEAR            PIC 9(2).
008790                    25  SYSTEM-MONTH           PIC 9(2).
008791                    25  SYSTEM-DAY             PIC 9(2).
008792                 20 HOUR-AND-MINUTE            PIC 9(4).
008793                 20 INTERN-EXTERN-IND          PIC X.
008794                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
008795                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
008796                 20 BATCH-CODE                 PIC XX.
008797                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
008798                 20  SEQUENCE-NO               PIC 9(5).
008799             15  CLIENT-ID-NUMBER              PIC X(15).
008800             15  ADMN-POST-NUMBER              PIC X(12).
008801*            15  FILLER                        PIC X(55).          PP0810
008802             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
008803                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
008804                 20 RECORD-TYPE                PIC X(01).          PP0810
008805                 20 ACTION-IND                 PIC X(01).          PP0810
008806                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
      ****** MOD006 ****** 11/05/04 ******* START ****** WMCCABE *******       
008807*                20 PPLUS-FUTURE-USE           PIC X(37).          MOD006
                       20 ORIG-PROCESS-DATE          PIC 9(08).          MOD006
                       20 ORIG-PROCESS-DATE-X        REDEFINES           MOD006
                          ORIG-PROCESS-DATE          PIC X(08).          MOD006
                       20 PPLUS-FUTURE-USE           PIC X(29).          MOD006
      ****** MOD006 ****** 11/05/04 *******  END  ****** WMCCABE *******       
008810             15  ERROR-AREA.
008900                 20  ERROR-CODE                PIC  X(04)
009000                                               OCCURS 10 TIMES.
009010         10  FUND-NUMBER                       PIC X(03).
009011         10  FILLER                            PIC X(38).
009020     05  BROKER-DEALER-INFO.
009030         10  TRADE-PARTNER-ID-NUM              PIC X(20).
009040         10  CLEARINGHOUSE-NAME                PIC X(30).
009050         10  TRADE-PARTNER-CTL-NUM             PIC X(30).
009060         10  CLEARINGHOUSE-CTL-NUM             PIC X(30).
009070         10  DISTRIB-CUST-ACCT-NUM             PIC X(30).
009080         10  DISTRIB-TRX-ID-NUM                PIC X(30).
009090         10  APPLICATION-CTL-NUM               PIC X(20).
009091         10  FILLER-FUTURE-USE                 PIC X(68).
009100     05  TRANSACTION-INFORMATION.
009200         10  POLICY-ADMIN-INFO.
009300             15  INSURED-LAST-NAME           PIC X(35).
009400             15  POLICY-STATUS               PIC X.
009500             15  FILLER                      PIC X(100).
009600         10  TRX-INPUT-INFO.
009700             15  1035-INDICATOR              PIC X.
009800             15  FREE-WITHDRAWAL-AMOUNT-X.
009810                 20  FREE-WITHDRAWAL-AMOUNT  PIC S9(9)V99 COMP-3.
009900             15  PROCESS-AMOUNT-X.
009910                 20  PROCESS-AMOUNT          PIC S9(9)V99 COMP-3.
010000             15  USER-AREA1                  PIC X(60).
010100             15  USER-AREA2                  PIC X(60).
010200             15  FILLER                      PIC X(100).
010300         10  TRX-OUTPUT-INFO.
010400             15  TOTAL-POLICY-COMMISSIONS-X.
010410                 20  TOTAL-POLICY-COMMISSIONS
010420                                             PIC S9(9)V99 COMP-3.
010500             15  TOTAL-POLICY-RECOUPMENTS-X.
010510                 20  TOTAL-POLICY-RECOUPMENTS
010520                                             PIC S9(9)V99 COMP-3.
010600             15  LAST-FIN-ACTIVITY-DATE.
010700                 20  LAST-FIN-ACTIVITY-YYYY  PIC X(04).
010800                 20  LAST-FIN-ACTIVITY-MM    PIC X(02).
010900                 20  LAST-FIN-ACTIVITY-DD    PIC X(02).
010910             15  LAST-FIN-ACTIVITY-DATE-R    REDEFINES
010920                 LAST-FIN-ACTIVITY-DATE      PIC X(08).
011000             15  PCR-STATUS-DATE.
011100                 20  PCR-STATUS-DATE-YYYY    PIC X(04).
011200                 20  PCR-STATUS-DATE-MM      PIC X(02).
011300                 20  PCR-STATUS-DATE-DD      PIC X(02).
011310             15  PCR-STATUS-DATE-R           REDEFINES
011320                 PCR-STATUS-DATE             PIC X(08).
011400             15  CHRGBK-METHOD               PIC X.
011500                 88  ACCUMS-USED             VALUE 'A'.
011600                 88  HISTORY-SURRENDERED     VALUE 'H'.
011700                 88  NO-CHRGBKS-PROCESSED    VALUE 'N'.
011800             15  CHRGBK-HIST-MODE            PIC X.
011900                 88  FIFO-USED               VALUE 'F'.
012000                 88  LIFO-USED               VALUE 'L'.
012100             15  LAST-SURRD-PROCESS-DATE     PIC X(8).
012200             15  LAST-SURRD-FILE-CODE-X.
012210                 20  LAST-SURRD-FILE-CODE    PIC S9(5)    COMP-3.
012300             15  LAST-SURRD-PREMIUM-X.
012310                 20  LAST-SURRD-PREMIUM      PIC S9(9)V99 COMP-3.
012400             15  AUXILIARY-TRX-IND           PIC X.
012500                 88  AUX-RECS-CREATED        VALUE 'Y'.
012510             15  UNDERWRITING-STATUS-CODE    PIC XX.
012600             15  FILLER                      PIC X(218).
