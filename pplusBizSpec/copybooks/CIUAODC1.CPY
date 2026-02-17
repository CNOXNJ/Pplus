000100*& DOS 01
000200*01  TRANSACTION-COMMON-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* ESM066 Z001726 2005  COMPLEX CHANGES AND EXPANDED DELETE       * ESM066
000900*                      FUNCTIONALITY                             * ESM066
      * ENH955 CT07487 2008  POLICY HISTORY NORMALIZATION.             * ENH955
      * ENH954 CT07962 2009  REAL TIME FINANCIALS.  REDEFINITION OF    * ENH954
      *                      SORT-CLASS-CODE IS NECESSARY FOR FRONT END* ENH954
      *                      TO ACCOMPLISH TRANSACTION RECORD SORTING  * ENH954
      *                      WITHIN A GIVEN EVENT (SORT-CLASS-CODE IS  * ENH954
      *                      ONE OF THE FIELDS USED IN THE SORTING     * ENH954
      *                      PROCESS)                                  * ENH954
      * MOD075 ZC00474 11/04  NEW CONSECO PRODUCT CODES                *MOD075
      * MOD006   WGM  11/04  CONSECO - ADD ORIG-PROCESS-DATE           * MOD006
F55964* 55964  CNO4ZK  2022  DSS-F CYCLE CONSOLIDATION                 *
001000*================================================================*
001100
001900     05  RDW-LENGTH                        PIC S9(04) COMP.
002000     05  FILLER                            PIC  X(02).
002100     05  TRX-COMMON-AREA-KEY.
002200         10  COMPANY-CODE                  PIC  X(03).
002300         10  POLICY-NUMBER                 PIC  X(15).
002500         10  AGENT-ID                      PIC  X(10).
002600         10  AGENT-PROFILE                 PIC  X(03).
002700         10  TRX-CODE                      PIC  X(04).
002800             88  ADVANCE-COMMISSIONS-TRX VALUE 'AA' 'NAA' 'FA'.
002801             88  ARCHIVE-TRX                     VALUE 'ARCH'.
002810             88  SUBMIT-ADVANCE-TRX              VALUE 'NAA'.
002820             88  FIRST-PREM-ADVANCE-TRX          VALUE 'FA '.
002900             88  ANNIVERSARY-TRX                 VALUE 'AN  '.
003000             88  ASSET-BASED-COMM-EXTRACT        VALUE 'ABC '.
003100             88  POLICY-DELETE-TRX               VALUE 'BE  '
003101                                                       'NBE '.
003102             88  NEW-BUSINESS-POLICY-DELETE-TRX  VALUE 'NBE '.
003110             88  COVERAGE-DELETE-TRX             VALUE 'BR  '
003120                                                       'NBR '.
003121             88  COVERAGE-CANCEL-TRX             VALUE 'QR  '
003122                                                       'NQR '.
003130             88  NEW-BUSINESS-COVER-DELETE-TRX   VALUE 'NBR '.
003140             88  NEW-BUSINESS-COVER-CANCEL-TRX   VALUE 'NQR '.
003200             88  AGENT-MAINTENANCE-TRX           VALUE 'CAI '.
003300             88  AGENT-ADJUSTMENT-TRX            VALUE 'CAJ '.
003301             88  PRODUCER-PRECALC-TRX            VALUE 'CAJX'.
003400             88  MASS-AGENT-TERMINATION          VALUE 'CAM '.
003411             88  AGENCY-KEYCHANGE-TRX            VALUE 'CKCA'.
003420             88  AGENT-KEYCHANGE-TRX             VALUE 'CKCB'.
003430             88  ACR-KEYCHANGE-TRX               VALUE 'CKCC'.
003431             88  AGENT-TAX-ID-KEYCHANGE          VALUE 'CKCD'.
003440             88  KEYCHANGE-TRX            VALUE 'CKCA' 'CKCB'
003450                                                'CKCC' 'CKCD'.
003500             88  MAILING-LABEL-REQUEST-TRX       VALUE 'CLA '.
003600             88  ADVANCE-BALANCE-ADJUSTMENT-TRX  VALUE 'CPD '.
003800             88  POLICY-AGENT-CHANGE-TRX         VALUE 'CPH '.
003810             88  HIERARCHY-CHANGE-TRX            VALUE 'CHR '.
003910             88  AGENT-POLICY-COMM-ADJ-TRX       VALUE 'CPK '.
003911             88  POLICY-REPOSITION-TRX           VALUE 'CPR '.
003912             88  MASS-AGENT-CHANGE-TRX           VALUE 'CPM '.
003920             88  WRITING-AGENT-CHANGE-TRX        VALUE 'CPW '.
004000             88  MASS-SUPERIOR-AGENT-CHANGE-TRX  VALUE 'CSA '.
004002             88  MASS-SUPERIOR-CHANGE-TRX        VALUE 'CSM '.
004100             88  POLICY-ADD-TRX                  VALUE 'EA  '
004110                                                       'RPEA'
F55964                                                       'NBEA'
F55964                                                       'CVEA'
F55964                                                       'NCEA'
004200                                                       'NEA '.
004300             88  POLICY-ISSUE-TRX                VALUE 'EA  '
F55964                                                       'NCEA'
004301                                                       'RPEA'.
F55964             88  POLICY-CONVERSION-TRX           VALUE 'CVEA'.
004304             88  POLICY-SUBMIT-TRX               VALUE 'NEA '
F55964                                                       'NBEA'
F55964                                                       'NCEA'.
004305             88  POLICY-KEY-CHANGE-TRX           VALUE 'EE  '.
004310             88  POLICY-REISSUE-TRX              VALUE 'ER  '.
                   88  GOAL-ACHIEVEMENT-TRX            VALUE 'GOAL'.     ENH906
004311             88  COVERAGE-REISSUE-TRX            VALUE 'GR  '.     ESM066
004320             88  COVERAGE-ADD-TRX                VALUE 'GS  '
F55964                                                       'NBGS'
F55964                                                       'CVGS'
004330                                                       'NGS '.
004340             88  COVERAGE-ISSUE-TRX              VALUE 'GS  '
F55964                                                       'CVGS'.
F55964             88  COVERAGE-CONVERSION-TRX         VALUE 'CVGS'.
004350             88  COVERAGE-SUBMIT-TRX             VALUE 'NGS '
F55964                                                       'NBGS'.
004400             88  BILLING-CHANGE-TRX              VALUE 'LBI '.
004500             88  CONTRACT-CHANGE-TRX             VALUE 'LCI '.
004510             88  NGS-GS-CHANGE-TRX               VALUE 'LGS'.
004600             88  REA-EA-CHANGE-TRX               VALUE 'LREA'.
004620             88  PARTIAL-PAYMENT-TRX             VALUE 'NP  '.
F55964             88  INCLUSIVE-PAYMENT-TRX
F55964                           VALUE 'NA' 'NAO' 'ND' 'RA'
F55964                                 'MA' 'MAO' 'NAI'.
F55964             88  INCLUSIVE-REG-PAYMENT-TRX
F55964                           VALUE 'NA' 'NAO' 'ND' 'RA'.
004900             88  REG-PAYMENT-TRX
005000                 VALUE 'NA' 'NAI' 'ND' 'NF' 'NP' 'NV' 'RA'.
005400             88  DUMP-IN-PAYMENT-TRX             VALUE 'MA  '
005500                                                       'ME  '.
005510             88  INCLUSIVE-DUMP-IN-PAYMENT-TRX   VALUE 'MA  '
005520                                                  'MAO ' 'ME  '.
005600             88  PAYMENT-TRX
005610              VALUE 'NA' 'NAI' 'ND' 'NF' 'NP' 'NV' 'RA' 'MA' 'ME'.
005800             88  DEATH-TRX                       VALUE 'PA  '.
005801             88  JOINT-DEATH-TRX                 VALUE 'PJ  '.
005805             88  FULL-ACCELERATION-TRX           VALUE 'PHF'.
005810             88  HIST-TERM-TRX VALUE 'PA' 'QA' 'TB' 'TL' 'TQ'
005811                                     'TA' 'TK' 'TW' 'TY' 'TZ'
005812                                     'PJ'
005813                                     'NQA' 'PHF'.
005900             88  RAPID-ENTRY-TRX                 VALUE 'REA '.
006000             88  REINSTATEMENT-TRX               VALUE 'RA  '.
006100             88  RETAINED-COMMISSIONS-TRX        VALUE 'RC  '.
006200             88  CANCELLATION-TRX                VALUE 'QA  '
006210                                                       'NQA '.
006220             88  NEW-BUSINESS-CANCEL-TRX         VALUE 'NQA '.
006230             88  QUALIFIER-CHANGE-TRX            VALUE 'NCR '.
006300             88  FULL-SURRENDER-TRX              VALUE 'TA  '.
006400             88  PARTIAL-SURRENDER-TRX           VALUE 'TB  '.
006401             88  FULL-PART-SURRENDER-TRX         VALUE 'TA  '
006402                                                       'TB  '.
006403             88  ANNUITY-PAYOUT-TRX              VALUE 'TK  '.
006410             88  FULL-ANNUITIZATION-TRX          VALUE 'TZ  '.
006420             88  PARTIAL-ANNUITIZATION-TRX       VALUE 'TY  '.
006500             88  WITHDRAWAL-TRX                  VALUES 'TW  '
006600                                                        'TQ  '.
006610             88  PART-SURR-WITH-TRX              VALUES 'TB  '
006620                                                        'TQ  '
006621                                                        'TK  '
006630                                                        'TW  '
006640                                                        'TY  '.
006700             88  SCHEDULE-FILE-TRX               VALUE '9999'.
006800             88  SCHEDULE-RECOUP-TRX             VALUE 'UA  '.
006810             88  COST-OF-INSURANCE-TRX           VALUE 'XA  '.
006900             88  TERMINATION-TRX  VALUE 'TA' 'QA' 'PA' 'TL' 'TZ'
006901                                        'PJ'
006910                                        'NQA' 'PHF'.
007000             88  TRX-CODE-BYPASS-AMTS    VALUE  'BE  ' 'BR  '
007100                                                'EA  ' 'ER  '
007200                                                'GS  ' 'RPEA'
F55964                                                'NCEA' 'NBEA'
F55964                                                'CVEA'
007210                                                'CKCA' 'CKCB'
007220                                                'CKCC' 'CKCD'
007300*                                               'CAI ' 'CAJ '.     ESM066
007301                                                'CAI ' 'CAJ '      ESM066
007302                                                'GR  '.            ESM066
007310             88  GROUP-INFO-TRX          VALUE 'BE  '
007320                                               'QA  '
007330                                               'PA  '
007340                                               'TK  '
007350                                               'TY  '
007360                                               'TYR '
007370                                               'TZ  '.
007400             88  IRREVERSIBLE-TRX  VALUE  'LCI' 'RC'.
007500             88  INTERNALLY-SCHEDULED-TRX VALUE 'AN'  'UA'.
                   88  AUXILIARY-PARTIAL-SURR   VALUE 'APS '.           ENH955
007900         10  EFFECTIVE-DATE.
008000             15  EFFECTIVE-YYYY            PIC  9(04).
008100             15  EFFECTIVE-MM              PIC  9(02).
008200             15  EFFECTIVE-DD              PIC  9(02).
008300         10  EFFECTIVE-DATE-R REDEFINES
008400             EFFECTIVE-DATE                PIC 9(08).
008500         10  ONLINE-DATE-TIME-STAMP.
008600             15  DATE-PROCESSED            PIC  9(07) COMP-3.
008700             15  TIME-PROCESSED            PIC  9(07) COMP-3.
008800         10  GROUP-PROCESS-INDICATOR       PIC  X(01).
008810             88  CLIENT-LEVEL              VALUE 'C' 'G'.
008811             88  GROUP-PLAN-LEVEL          VALUE 'G'.
008820             88  POLICY-LEVEL              VALUE 'P'.
008830         10  FILLER                        PIC  X(10).
008900     05  HEADER-INFO.
009000         10  ORIGINATOR-INFO.
009100             15  OPER-ID                   PIC  X(04).
009200             15  TERM-ID                   PIC  X(04).
009300             15  ORIGINATOR-CODE           PIC  X(08).
009400         10  ONLINE-DELETED-REVISED-IND    PIC  X(01).
009500             88  DELETED-TRANSACTION       VALUE 'D'.
009600             88  REVISED-TRANSACTION       VALUE 'R'.
009700         10  SORT-CLASS-CODE               PIC  X(01).
               10  SORT-CLASS-CODE-R REDEFINES                           ENH954
                   SORT-CLASS-CODE               PIC  9(01).             ENH954
009800         10  SORT-SEQUENCE                 PIC  9(03).
009900         10  SORT-DATE.
010000             15  SORT-YYYY                 PIC  9(04).
010100             15  SORT-MM                   PIC  9(02).
010200             15  SORT-DD                   PIC  9(02).
010210         10  SORT-DATE-R                   REDEFINES
010220             SORT-DATE                     PIC  9(08).
010300         10  FILE-CODE                     PIC S9(5) COMP-3.
010400         10  PROCESS-DATE.
010500             15  PROCESS-YYYY              PIC  9(04).
010600             15  PROCESS-MM                PIC  9(02).
010700             15  PROCESS-DD                PIC  9(02).
010710         10  PROCESS-DATE-R                REDEFINES
010720             PROCESS-DATE                  PIC  9(08).
010800         10  SYSTEM-SOURCE-CODE            PIC  X(02).
010900             88  DSS-GENERATED             VALUE 'DS'.
010910             88  ONLINE-TRX                VALUE 'OL'.
011000             88  VANTAGE-ONE               VALUE 'V1' 'VR'.
011010             88  VANTAGE-ONE-REALTIME      VALUE 'VR'.
011100             88  UNIVERSAL-LIFE            VALUE 'UL'.
011200             88  NEW-BUSINESS              VALUE 'NB'.
011210             88  RPS-GENERATED             VALUE 'RP'.
011220             88  SECONDARY-COMP-GENERATED  VALUE 'SC'.
011300         10  REVERSAL-CODE                 PIC X(01).
011400             88  REVERSAL-TRX              VALUE 'R'.
011500         10  REVERSAL-DATE.
011600             15  REVERSAL-YYYY             PIC  9(04).
011700             15  REVERSAL-MM               PIC  9(02).
011800             15  REVERSAL-DD               PIC  9(02).
011810         10  REVERSAL-DATE-R               REDEFINES
011820             REVERSAL-DATE                 PIC  9(08).
011900         10  REVERSAL-FILE-CODE            PIC S9(5) COMP-3.
012000         10  SOURCE-OF-TRX-CODE            PIC  X.
012100             88  EXPLODED-PRIME-EVENT      VALUE '0'.
012200             88  INTERNAL-REVERSAL         VALUE '1'.
012300             88  EXTERNAL-TRX              VALUE '2'.
012400             88  INTERNAL-TRX              VALUE '3'.
012500             88  REAPPLY-TRX               VALUE '4'.
012510             88  AUXILIARY-TRX             VALUE '5'.
012520             88  PARTIAL-REVERSAL          VALUE 'P'.
012600         10  TRX-AMOUNT                    PIC S9(9)V99 COMP-3.
012700         10  ADMIN-SEQUENCE-NO             PIC S9(11)   COMP-3.
012710         10  COVERAGE-SEQUENCE-NO          PIC XX.
012720         10  EXPLODE-INDICATOR             PIC X.
012721             88  EXPLODED-TYPE-TRX      VALUE 'Y'.
012722         10  PRODUCT-CODE.
012725                88  ANNUITY-PRODUCT     VALUE 'A1' 'A2' 'A3' 'A4'.
012726                88  ISWL-PRODUCT        VALUE 'I1' 'I2'.
012727                88  TRAD-PRODUCT        VALUE 'T1' 'T2'.
012728                88  UL-PRODUCT          VALUE 'U1' 'U2'.
012729                88  COMMISSION-PRODUCT  VALUE 'C1'.
                      88  CONSECO-B1-CA-D1-GR-H1  VALUE 'B1' 'CA' 'D1'  MOD075
                                                        'GR' 'H1'.      MOD075
012730             15  PRODUCT-CODE-PREFIX       PIC X.
012731             15  PRODUCT-CODE-SUFFIX       PIC X.
012740         10  FILLER                        PIC X(5).
012750         10  CLIENT-CONTROL-NUMBER.
012760             15  SYSTEM-DATE.
012770                 20  SYSTEM-YEAR            PIC 9(2).
012780                 20  SYSTEM-MONTH           PIC 9(2).
012790                 20  SYSTEM-DAY             PIC 9(2).
012791             15  HOUR-AND-MINUTE            PIC 9(4).
012792             15  INTERN-EXTERN-IND          PIC X.
012793                 88  EXTERNAL-EXPL-TRX      VALUE 'E'.
012794                 88  INTERNAL-EXPL-TRX      VALUE 'I'.
012795             15  BATCH-CODE                 PIC XX.
012796                 88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
012797             15  SEQUENCE-NO                PIC 9(5).
012798         10  CLIENT-ID-NUMBER               PIC X(15).
012799         10  ADMN-POST-NUMBER               PIC X(12).
012800         10  PPLUS-TRX-COMMON-FETCH-DATA.
012801            15 ORIG-EFFECTIVE-DATE          PIC 9(08).
012802            15 RECORD-TYPE                  PIC X(01).
012803            15 ACTION-IND                   PIC X(01).
012804            15 HISTORY-PROCESS-DATE         PIC 9(08).
      ****** MOD006 ****** 11/05/04 ******* START ****** WMCCABE *******
012805*           15 PPLUS-FUTURE-USE             PIC X(37).             MOD006
                  15 ORIG-PROCESS-DATE            PIC 9(08).             MOD006
                  15 ORIG-PROCESS-DATE-X          REDEFINES              MOD006
                     ORIG-PROCESS-DATE            PIC X(08).             MOD006
                  15 PPLUS-FUTURE-USE             PIC X(29).             MOD006
      ****** MOD006 ****** 11/05/04 *******  END  ****** WMCCABE *******
012810         10  ERROR-AREA.
012900             15  ERROR-CODE                PIC  X(04)
013000                                           OCCURS 10 TIMES.
013010
013011
013012         10  FUND-NUMBER                   PIC X(03).
013013         10  FUND-NUMBER-COMP REDEFINES
013014             FUND-NUMBER                   PIC S9(3) COMP.
013015         10  FUND-NUMBER-NUM     REDEFINES
013016             FUND-NUMBER                   PIC 9(03).
013017         10  FILLER                        PIC X(38).
013018
013019
013020     05  BROKER-DEALER-INFO.
013030         10  TRADE-PARTNER-ID-NUM          PIC X(20).
013040         10  CLEARINGHOUSE-NAME            PIC X(30).
013050         10  TRADE-PARTNER-CTL-NUM         PIC X(30).
013060         10  CLEARINGHOUSE-CTL-NUM         PIC X(30).
013070         10  DISTRIB-CUST-ACCT-NUM         PIC X(30).
013080         10  DISTRIB-TRX-ID-NUM            PIC X(30).
013090         10  APPLICATION-CTL-NUM           PIC X(20).
013091         10  FILLER-FUTURE-USE             PIC X(68).
013100     05  TRANSACTION-INFORMATION.
013200         10  FILLER                        PIC  X(4100).
