      *& DOS 01                                                                 
000200*01  POLICY-HIERARCHY-RECORD.                                             
      *================================================================*        
      *                  COPYBOOK MODIFICATIONS                        *        
      *================================================================*        
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *        
      * -------- ----- ----  ------------------------------------------*        
      *  ENH1.5  KLP  10/02  DATA INTEGRITY                            *        
      * ENH669 CT04962 02/03 INHERITANCE/DEFAULTING OF                 *        
      *                      DISTRIBUTOR ATTRIBUTES                    *        
      * ENH905   2135  2008  ENHANCED LICENSE AND APPOINTMENT          * ENH905 
      * SPR2528  7962  2009  FIX VALIDATION FOR CPW/CPH/CHR            * SPR2528
F55964* 55964  CNO4ZK  2022  DSS-F CYCLE CONSOLIDATION                 *        
      *================================================================*        
001300     05  ALTERNATE-PHR-KEY.                                               
001400         10  COMPANY-CODE                 PIC X(03).                      
001500         10  AGENT-NUMBER.                                                
001600             15  AGENT-ID                 PIC X(10).                      
001700             15  AGENT-PROFILE            PIC X(03).                      
               10  LEVEL1-AGENT-ROLE-CODE       PIC X(02).                      
001800         10  POLICY-EFFECTIVE-DATE.                                       
001900             15  POLICY-EFFECTIVE-YYYY    PIC 9(04).                      
002000             15  POLICY-EFFECTIVE-MM      PIC 9(02).                      
002100             15  POLICY-EFFECTIVE-DD      PIC 9(02).                      
002110         10  POLICY-EFFECTIVE-DATE-R      REDEFINES                       
002120             POLICY-EFFECTIVE-DATE        PIC 9(08).                      
               10  LEVEL1-AGENT-NUMBER.                                         
                   15  LEVEL1-AGENT-ID          PIC X(10).                      
                   15  LEVEL1-AGENT-PROFILE     PIC X(03).                      
002300         10  POLICY-NUMBER                PIC X(15).                      
002500         10  PRODUCER-GROUP-CODE          PIC X(02).                      
002600     05  PHR-KEY.                                                         
003000         10  COMPANY-CODE                 PIC X(03).                      
003100         10  POLICY-NUMBER                PIC X(15).                      
003200         10  PRODUCER-GROUP-CODE          PIC X(02).                      
               10  LEVEL1-AGENT-ROLE-CODE       PIC X(02).                      
               10  LEVEL1-AGENT-NUMBER.                                         
                   15  LEVEL1-AGENT-ID          PIC X(10).                      
                   15  LEVEL1-AGENT-PROFILE     PIC X(03).                      
003500         10  TERMINATION-DATE.                                            
003600             15  TERMINATION-YYYY         PIC 9(04).                      
003700             15  TERMINATION-MM           PIC 9(02).                      
003800             15  TERMINATION-DD           PIC 9(02).                      
003801         10  TERMINATION-DATE-R           REDEFINES                       
003802             TERMINATION-DATE             PIC 9(08).                      
003803         10  HIERARCHY-LEVEL              PIC X(02).                      
003804             88  WRITING-AGENT            VALUE '01'.                     
003810         10  AGENT-NUMBER.                                                
003820             15  AGENT-ID                 PIC X(10).                      
003830             15  AGENT-PROFILE            PIC X(03).                      
004200     05  LAST-CHANGE-OPERATOR             PIC X(08).                      
004300     05  LAST-CHANGE-DATE.                                                
004400         10  LAST-CHANGE-YYYY             PIC 9(04).                      
004500         10  LAST-CHANGE-MM               PIC 9(02).                      
004600         10  LAST-CHANGE-DD               PIC 9(02).                      
004610     05  LAST-CHANGE-DATE-R               REDEFINES                       
004620         LAST-CHANGE-DATE                 PIC 9(08).                      
005100     05  PAY-AGENT-HIERARCHY.                                             
005200         10  HIERARCHY-EFFECTIVE-DATE.                                    
005300             15  HIERARCHY-EFFECTIVE-YYYY PIC 9(04).                      
005400             15  HIERARCHY-EFFECTIVE-MM   PIC 9(02).                      
005500             15  HIERARCHY-EFFECTIVE-DD   PIC 9(02).                      
005510         10  HIERARCHY-EFFECTIVE-DATE-R   REDEFINES                       
005520             HIERARCHY-EFFECTIVE-DATE     PIC 9(08).                      
006400         10  ADVANCE-BALANCE              PIC S9(09)V99 COMP-3.           
006500         10  CONTRACT-TYPE-CODE           PIC X(06).                      
006600         10  FIRST-YEAR-COMMISSIONS COMP-3.                               
007001             15  CATEGORY-1-COMMISSIONS   PIC S9(09)V99.                  
007002             15  CATEGORY-2-COMMISSIONS   PIC S9(09)V99.                  
007003             15  CATEGORY-3-COMMISSIONS   PIC S9(09)V99.                  
007004             15  DUMP-IN-COMMISSIONS      PIC S9(09)V99.                  
007005         10  RENEWAL-COMMISSIONS COMP-3.                                  
007006             15  CATEGORY-1-COMMISSIONS   PIC S9(09)V99.                  
007007             15  CATEGORY-2-COMMISSIONS   PIC S9(09)V99.                  
007008             15  CATEGORY-3-COMMISSIONS   PIC S9(09)V99.                  
007009             15  DUMP-IN-COMMISSIONS      PIC S9(09)V99.                  
007300         10  ASSET-BASED-COMMISSIONS      PIC S9(09)V99 COMP-3.           
007400         10  COI-COMMISSIONS              PIC S9(09)V99 COMP-3.           
007800         10  SURRENDERED-COMMISSIONS      PIC S9(09)V99 COMP-3.           
007810         10  NEXT-SCHEDULED-RECOUPMENT-DATE.                              
007820             15  NEXT-RECOUP-YYYY         PIC 9999.                       
007830             15  NEXT-RECOUP-MM           PIC 99.                         
007840             15  NEXT-RECOUP-DD           PIC 99.                         
007841         10  NEXT-SCHEDULED-RECOUPMENT-DT-R   REDEFINES                   
007842             NEXT-SCHEDULED-RECOUPMENT-DATE   PIC 9(8).                   
007850         10  SERVICE-FEES COMP-3.                                         
007860             15  CATEGORY-1-COMMISSIONS   PIC S9(09)V99.                  
007870             15  CATEGORY-2-COMMISSIONS   PIC S9(09)V99.                  
007880             15  CATEGORY-3-COMMISSIONS   PIC S9(09)V99.                  
007890             15  DUMP-IN-COMMISSIONS      PIC S9(09)V99.                  
007891         10  EXPENSE-ALLOWANCES           PIC S9(09)V99 COMP-3.           
007892         10  SURRENDERED-EXP-ALLOWANCES   PIC S9(09)V99 COMP-3.           
007900     05  CPM-COUNTER                      PIC S9(03) COMP-3.              
           05  WACC-INDICATOR                   PIC X(01).                      
159771********************AR159771 CHANGES START************                    
159771*    05  FILLER                           PIC X(54).                      
159771     05  LICENSE-ERROR-CODE               PIC X(04).                      
F55964*    05  FILLER                           PIC X(50).                      
159771********************AR159771 CHANGES END   ***********                    
F55964     05  CAF-OTO-CODE                     PIC X(06).                      
F55964     05  FILLER                           PIC X(44).                      
008000     05  RETAINED-COMM-BALANCE            PIC S9(09)V99 COMP-3.           
008100     05  COMMISSION-RATE-OVERRIDE         PIC S9(3)V9(6) COMP-3.          
008110     05  COMMISSION-RATE-PERCENT REDEFINES                                
008120         COMMISSION-RATE-OVERRIDE         PIC S9V9(8)   COMP-3.           
008130     05  COMMISSION-RATE-PCT     REDEFINES                                
008140         COMMISSION-RATE-OVERRIDE         PIC S9(9)     COMP-3.           
008200     05  TABLE-ENTRY-OVERRIDE             PIC X(3).                       
008300     05  OVERRIDE-INDICATOR               PIC X.                          
008310         88  NO-OVERRIDE                  VALUE ' '.                      
008320         88  RATE-OVERRIDE                VALUE 'R'.                      
008330         88  TABLE-ENTRY-OVERRIDDEN       VALUE 'T'.                      
008340     05  COVERAGE-PHASE-AREA.                                             
008400*        10  COVERAGE-PHASE      OCCURS 99 TIMES PIC XX.           ENH905 
               10  COVERAGE-PHASE-ENTRIES       OCCURS 99 TIMES.         ENH905 
                   15  COVERAGE-PHASE           PIC XX.                  ENH905 
                   15  VALIDATION-INDICATOR     PIC X.                   ENH905 
                       88  PRODUCER-PASSED-VALIDATION                    ENH905 
                                                VALUE 'Y'.               ENH905 
                       88  PRODUCER-IS-EXEMPT   VALUE 'E'.               ENH905 
                       88  PRODUCER-FAILED-EA   VALUE 'N'.               ENH905 
                       88  PRODUCER-FAILED-GS   VALUE 'C'.               ENH905 
                       88  PRODUCER-FAILED-NA   VALUE 'P'.               ENH905 
                       88  PRODUCER-FAILED-CPW  VALUE 'A'.               SPR2528
                       88  PRODUCER-FAILED-CPH  VALUE 'B'.               SPR2528
                       88  PRODUCER-FAILED-CHR  VALUE 'D'.               SPR2528
      *                88  FAILED-VALIDATIONS   VALUES 'P', 'C', 'N'.    ENH905 
                       88  FAILED-VALIDATIONS   VALUES 'P', 'C', 'N',    SPR2528
                                                       'A', 'B', 'D'.    SPR2528
008401     05  SEQUENCE-NO-AREA.                                                
008410*        10  SEQUENCE-NO         OCCURS 40 TIMES PIC XX.           ENH905 
               10  SEQUENCE-NO-ENTRIES          OCCURS 40 TIMES.         ENH905 
                   15  SEQUENCE-NO              PIC XX.                  ENH905 
                   15  VALIDATION-INDICATOR     PIC X.                   ENH905 
                       88  PRODUCER-PASSED-VALIDATION                    ENH905 
                                                VALUE 'Y'.               ENH905 
                       88  PRODUCER-IS-EXEMPT   VALUE 'E'.               ENH905 
                       88  PRODUCER-FAILED-EA   VALUE 'N'.               ENH905 
                       88  PRODUCER-FAILED-GS   VALUE 'C'.               ENH905 
                       88  PRODUCER-FAILED-NA   VALUE 'P'.               ENH905 
                       88  PRODUCER-FAILED-CPW  VALUE 'A'.               SPR2528
                       88  PRODUCER-FAILED-CPH  VALUE 'B'.               SPR2528
                       88  PRODUCER-FAILED-CHR  VALUE 'D'.               SPR2528
      *                88  FAILED-VALIDATIONS   VALUES 'P', 'C', 'N'.    ENH905 
                       88  FAILED-VALIDATIONS   VALUES 'P', 'C', 'N',    SPR2528
                                                       'A', 'B', 'D'.    SPR2528
           05  TIME-STAMP                       PIC X(26).              ENH1.5  
           05  POSITION-TYPE-IND                PIC X(02).              ENH669  
               88  COURTESY-CALC-ONLY          VALUE '01'.              ENH669  
           05  POSITION-TYPE-IND-NUM REDEFINES                          ENH669  
               POSITION-TYPE-IND                PIC 9(02).              ENH669   